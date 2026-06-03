# Домашнее задание 2: Минимальный детектор на DETR/Deformable-DETR
## Результаты эксперимента
* Логи tensorboard доступны в директории `runs`  
* Таблицы метрик map и map50 доступны в директории `output`  
* Чекпоинт обучения доступен в Releases под тэгом `hw2`

## Эксперимент
### Датасет
Для эксперимента было выбрано 10 классов из датасета COCO2017: `elephant`, `bear`, `zebra`, `giraffe`, `backpack`, `umbrella`, `handback`, `tie`, `suitcase`, `frisbee`  
Аугметации применяются на лету с использованием библиотеки `Albumentations`, применяемые аугментации:
  `PadIfNeeded(500, 500, border_mode=0)`
  `HorizontalFlip(p=0.5)`
  `RandomBrightnessContrast(p=0.5)`
  `HueSaturationValue(p=0.5)`
  `Rotate(limit=10, p=0.5)`
  `RandomScale(scale_limit=0.2, p=0.5)`
  `GaussianBlur(p=0.5)`
  `GaussNoise(p=0.5)`
### Модель
Для обучения была выбрана модель `facebook/detr-resnet-50` из репозиториев Hugging Face
### Обучение
Обучение происходило 10 эпох, валидация и логгирование происходили кажные 1000 шагов.  
**Шедулер:** `LinearLR(learning_rate=1e-5)`  
**Оптимизатор:** `AdamW(weight_decay=1e-4)`  
