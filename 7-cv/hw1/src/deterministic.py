import torch
import numpy as np
import random


class Deterministic:
    _seed: int
    _torch_rng_state: torch.Tensor
    _torch_cuda_rng_state: torch.Tensor

    @property
    def seed(self):
        return self._seed

    def __init__(self, seed: int):
        self._seed = seed

    def __enter__(self):
        self._torch_rng_state = torch.get_rng_state()

        random.seed(self._seed)
        np.random.seed(self._seed)
        torch.manual_seed(self._seed)

        if (torch.cuda.is_available()):
            self._torch_cuda_rng_state = torch.cuda.get_rng_state()

            torch.cuda.manual_seed(self._seed)
            torch.backends.cudnn.deterministic = True
            torch.backends.cudnn.benchmark = False

    def __exit__(self, _, __, ___):
        random.seed()
        np.random.seed()
        torch.set_rng_state(self._torch_rng_state)

        if (torch.cuda.is_available()):
            torch.cuda.set_rng_state(self._torch_cuda_rng_state)
            torch.backends.cudnn.deterministic = False
            torch.backends.cudnn.benchmark = False
