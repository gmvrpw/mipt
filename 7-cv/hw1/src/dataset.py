from math import floor
from typing import Optional
from torch.utils.data import DataLoader, Subset, random_split
from torchvision import datasets, transforms
from torchvision.datasets.cifar import CIFAR10

SIMPLE_CNN_TRANSFORMS = transforms.Compose([
    transforms.RandomResizedCrop(32, scale=(0.8, 1.0)),
    transforms.RandomHorizontalFlip(),
    transforms.ToTensor(),
    transforms.Normalize((0.4914, 0.4822, 0.4465),
                         (0.2023, 0.1994, 0.2010)),
])

VIT_TRANSFORMS = transforms.Compose([
    transforms.RandomResizedCrop(224, scale=(0.8, 1.0)),
    transforms.RandomHorizontalFlip(),
    transforms.ToTensor(),
    transforms.Normalize((0.4914, 0.4822, 0.4465),
                         (0.2413, 0.2378, 0.2564)),
])


class Dataset:
    _dataset: datasets.VisionDataset
    _class_names: list

    def __init__(self, transforms: transforms.Compose):
        self._transforms = transforms
        self._dataset = datasets.CIFAR10(
            root='./data', train=True, download=True, transform=transforms)
        self._class_names = list(self._dataset.classes)

    @property
    def class_names(self):
        return self._class_names

    def split(
        self,
        ratio: float, total_size: Optional[int] = None,
        batch_size: int = 32
    ) -> tuple[DataLoader[CIFAR10], DataLoader[CIFAR10]]:
        if total_size is None:
            total_size = len(self._dataset)

        val_size = floor(total_size * ratio)
        train_size = total_size - val_size

        train, val = random_split(
            Subset(self._dataset, range(total_size)),
            [train_size, val_size],
        )

        return (DataLoader(train, batch_size=batch_size, shuffle=True, num_workers=2),
                DataLoader(val, batch_size=batch_size, shuffle=False, num_workers=2))

    def sanity_check(self, batches: int = 5, batch_size: int = 32) -> DataLoader:
        return DataLoader(Subset(self._dataset, range(batches * batch_size)),
                          batch_size=batch_size, shuffle=False, num_workers=2)
