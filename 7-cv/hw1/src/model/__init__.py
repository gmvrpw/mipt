from .model import Model
from .simple_cnn import SimpleCnnModule
from .vit import VitModule


class SimpleCnn(Model):
    def __init__(self):
        super().__init__(module=SimpleCnnModule())


class Vit(Model):
    def __init__(self):
        super().__init__(module=VitModule())
