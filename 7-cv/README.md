# Computer Vision

*Семестр 7 в ВШПИ МФТИ.*

Домашние задания курса Computer Vision. Каждая папка — самостоятельный
эксперимент в PyTorch / HuggingFace со своей моделью, тренировочным циклом
и TensorBoard-логами.

## Работы

| Папка | Тема | README |
| --- | --- | --- |
| [`hw1`](./hw1) | Тренировочный цикл и linear probe на ViT-Tiny (CIFAR-10), baseline на собственной SimpleCNN | [README](./hw1/README.md) |
| [`hw2`](./hw2) | Минимальный детектор на DETR / Deformable-DETR (10 классов COCO 2017), Albumentations | [README](./hw2/README.md) |
| [`hw3`](./hw3) | Балансировка датасета синтетикой через Stable Diffusion XL + ControlNet, обучение кастомного ViT | [README](./hw3/README.md) |

## Стек

- Python, PyTorch
- HuggingFace Transformers / Diffusers
- Albumentations
- TensorBoard

## Запуск

В каждой работе общая схема:

```bash
pyenv install $(cat .python-version)
pyenv local $(cat .python-version)
python -m venv .
source ./bin/activate
pip install -r requirements.txt

python src/main.py
tensorboard serve --logdir ./runs
```
