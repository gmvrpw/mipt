from torch.utils import tensorboard
from torch.profiler import profile, schedule, ProfilerActivity, tensorboard_trace_handler
from deterministic import Deterministic
from dataset import SIMPLE_CNN_TRANSFORMS, VIT_TRANSFORMS, Dataset

from model import SimpleCnn, Vit


def simple_cnn_sanity_check(dataset: Dataset):
    cnn = SimpleCnn()

    data = [i for i in dataset.sanity_check(batches=2)]

    log_dir = f'runs/simple_cnn/sanity'
    logger = tensorboard.SummaryWriter(log_dir=log_dir)

    print('Sanity Checking SimpleCNN...')
    cnn.train(data, data, class_names=dataset.class_names,
              epochs=15, logger=logger)


def simple_cnn(dataset: Dataset):
    cnn = SimpleCnn()

    train, val = dataset.split(ratio=1/10)

    log_dir = f'runs/simple_cnn'
    logger = tensorboard.SummaryWriter(log_dir=log_dir)
    profiler = profile(
        activities=[
            ProfilerActivity.CPU,
            # Uncomment if using GPU
            # ProfilerActivity.CUDA,
        ],
        schedule=schedule(wait=0, warmup=0, active=50, repeat=1),
        on_trace_ready=tensorboard_trace_handler(log_dir)
    )

    print('Training SimpleCNN...')
    cnn.train(train, val, class_names=dataset.class_names,
              epochs=10, logger=logger, profiler=profiler)


def vit(dataset: Dataset):
    cnn = Vit()

    train, val = dataset.split(ratio=1/2)

    print(len(train), len(val))

    log_dir = f'runs/vit'
    logger = tensorboard.SummaryWriter(log_dir=log_dir)
    profiler = profile(
        activities=[
            ProfilerActivity.CPU,
            # Uncomment if using GPU
            # ProfilerActivity.CUDA,
        ],
        schedule=schedule(wait=0, warmup=0, active=50, repeat=1),
        on_trace_ready=tensorboard_trace_handler(log_dir)
    )

    print('Training ViT...')
    cnn.train(train, val, class_names=dataset.class_names,
              epochs=10, logger=logger, profiler=profiler)


if __name__ == '__main__':
    with Deterministic(seed=42) as _:
        simple_cnn_dataset = Dataset(
            transforms=SIMPLE_CNN_TRANSFORMS)
        simple_cnn_sanity_check(simple_cnn_dataset)
        simple_cnn(simple_cnn_dataset)

        # vit_dataset = Dataset(transforms=VIT_TRANSFORMS)
        # vit(vit_dataset)
