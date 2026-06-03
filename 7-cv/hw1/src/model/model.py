
from contextlib import nullcontext
from dataclasses import dataclass
from functools import reduce
from typing import Optional

from torch._prims_common import Tensor
from tqdm import tqdm

import torch
import torch.utils.tensorboard as tensorboard
from torch.utils.data import DataLoader
from torchmetrics.classification import F1Score, ConfusionMatrix

import matplotlib.pyplot as plt
import seaborn as sns


@dataclass
class EvalRecord:
    accuracy: float
    f1: float
    confusion_matrix: Tensor


class Model:
    _name: str
    _module: torch.nn.Module
    _loss: torch.nn.CrossEntropyLoss
    _optimizer: torch.optim.Optimizer
    _scheduler: torch.optim.lr_scheduler.LRScheduler

    def __init__(self, module: torch.nn.Module):
        self._module = module
        self._loss = torch.nn.CrossEntropyLoss()
        self._optimizer = torch.optim.Adam(
            self._module.parameters(), lr=0.001)
        self._scheduler = torch.optim.lr_scheduler.StepLR(
            self._optimizer, step_size=5, gamma=0.5)

    def train(
        self, train, val, class_names: list[str],
        epochs: int = 10,
        logger: Optional[tensorboard.SummaryWriter] = None,
        profiler: Optional[torch.profiler.profile] = None
    ) -> None:

        device = torch.device('cuda' if torch.cuda.is_available() else 'cpu')
        self._module.to(device)

        with profiler if profiler is not None else nullcontext() as prof:
            for epoch in tqdm(range(epochs)):
                epoch_loss = 0.0

                self._module.train()
                for inputs, labels in train:
                    epoch_loss += self._step(inputs, labels, device)
                    if prof is not None:
                        prof.step()

                eval_record = self._eval(val, num_classes=len(class_names))

                self._scheduler.step()

                if logger:
                    self._log_epoch(
                        epoch,
                        loss=epoch_loss / len(train),
                        accuracy=eval_record.accuracy,
                        f1=eval_record.f1,
                        confusion_matrix=eval_record.confusion_matrix,
                        class_names=class_names, logger=logger,
                    )

    def _step(self, inputs: Tensor, labels: Tensor, device: torch.device) -> float:
        inputs, labels = inputs.to(device), labels.to(device)
        self._optimizer.zero_grad()

        outputs = self._module(inputs)

        loss = self._loss(outputs, labels)
        loss.backward()

        self._optimizer.step()

        return loss.item()

    def _eval(self, val: DataLoader, num_classes: int) -> EvalRecord:
        device = torch.device('cuda' if torch.cuda.is_available() else 'cpu')

        preds, targets = [], []

        self._module.eval()
        with torch.no_grad():
            for inputs, labels in val:
                inputs, labels = inputs.to(device), labels.to(device)

                _, predicted = torch.max(self._module(inputs).data, 1)

                preds.append(predicted)
                targets.append(labels)

        total = reduce(lambda x, y: x + y.size(0), preds, 0)
        correct = reduce(lambda x, y: x +
                         (y[0] == y[1]).sum().item(), zip(preds, targets), 0)

        preds = torch.cat(preds)
        targets = torch.cat(targets)

        f1_metric = F1Score(task="multiclass", num_classes=num_classes,
                            average='macro').to(device)

        cm = ConfusionMatrix(
            task="multiclass", num_classes=num_classes).to(device)
        cm.update(preds, targets)

        return EvalRecord(accuracy=100 * correct / total,
                          f1=f1_metric(preds, targets),
                          confusion_matrix=cm.compute())

    def _log_epoch(self, epoch: int, loss: float, accuracy: float, f1: float, confusion_matrix: Tensor,
                   class_names: list[str],
                   logger: tensorboard.SummaryWriter) -> None:
        logger.add_scalar('Loss', loss, epoch)
        logger.add_scalar('Accuracy', accuracy, epoch)
        logger.add_scalar('F1', f1, epoch)
        logger.add_scalar('LR', self._scheduler.get_last_lr()[0], epoch)

        fig, ax = plt.subplots(figsize=(10, 8))
        sns.heatmap(confusion_matrix.cpu().numpy(), annot=True, fmt='d', cmap='Blues',
                    xticklabels=class_names, yticklabels=class_names, ax=ax)
        ax.set_xlabel('Predicted')
        ax.set_ylabel('True')
        ax.set_title('Confusion Matrix')

        logger.add_figure('ConfusionMatrix', fig, global_step=epoch)

        for name, param in self._module.named_parameters():
            logger.add_histogram(
                f'{name}/weights', param.data, epoch)
            if param.grad is not None:
                logger.add_histogram(f'{name}/grad', param.grad, epoch)
