# Домашнее задание 1: Тренировочный цикл и linear probe на ViT-Tiny
## Запуск
### Настройка окружения
#### pyenv
```bash
$ pyenv install $(cat .python-version)
$ pyenv local $(cat .python-version)
$ python -m venv .
$ source ./bin/activate
$ pip install -r requirements.txt
```

### Запуск экспериментов
```bash
$ python src/main.py
```

### TensorBoard
```bash
$ tensorboard serve --logdir ./runs
```

### Эксперименты
#### Датасет
Обучение происходило на датасете CIRAF-10

#### Модели

1. SimpleCNN.
    **Архитектура**: Два сверточных слоя с ReLU-активацией и max-pooling 2x2, за которыми следует линейный полносвязный слой:
    * **conv1** in: 3, out: 32, ядро 3x3, padding=1
    * **conv2** in: 32, out: 64, ядро 3x3, padding=1
    * **fc** in: 64 x 8 x 8, out: 10.

2. ViT-Tiny с обученной линейной "головой"

#### Процесс обучения
Все модели обучались минимизировать **CrossEntropyLoss** с оптимизатором **Adam**(`lr=1e-3`) и **StepLR**(`step_size=5`, `gamma=0.5`) шедулером.
Loss, Accuracy, macro-F1, LR и Confusion Matrix логируются для каждой эпохи. Первые 50 шагов обучения (батчей) сохраняются профилировщиков для дальнейшего
изучения.

Обучение проиcходит на H4 райтайме Google Colab.

#### Эксперименты
##### SimpleCNN Sanity Check.
Цель: оценить способность к обучению у модели в целом. Ожидаем увидеть 100% accuracy.
Берем первые 2 бача (batch_size=32) как train и val, смотрим на метрики обучения.

##### SimpleCNN Train.
Цель: оценить результат обучения на всем датасете, оценить потребление ресурсов.
Разделяем датасет на val и train в отношении 1/10, обучаем и смотрим на валидационные метрики.

##### ViT Train.
Цель: оценить результат обучения на всем датасете, оценить потребление ресурсов.
Разделяем датасет на val и train в отношении 1/10, обучаем и смотрим на валидационные метрики.

#### Результаты
Подробные результаты по эпохам приведены в TensorBoard, и `.pt.trace.json` файлах в директории `./runs`

1. **SimpleCNN Sanity Check.** Модель показывает значение 100% accuracy уже на 11 эпохе, делаю вывод, что модель обучается и можно пробовать скармливать ей весь датасет.

![SimpleCNN Sanity Check Confusion Matrix](assets/simple_cnn_sanity_cm.png)

2. **SimpleCNN Train.** Модель показывает на 10 эпохе значение accuracy = 71%.
   
![SimpleCNN Sanity Check Confusion Matrix](assets/simple_cnn_cm.png)

3. **ViT Train.** Модель показывает на 10 эпохе значение accuracy = 82%.
   
![SimpleCNN Sanity Check Confusion Matrix](assets/vit_cm.png)

##### Общие выводы
1. `ViT-Tiny` с обученной линейной "головой" показывает результат `accuracy` на 10 процентных пунктов выше чем `SimpleCNN`, аналогично с `macro-F1`: **0.82** против **0.71**
2. `ViT-Tiny` быстрее сходится: **5** эпоха против **10** для `SimpleCNN`
3. `ViT-Tiny` в среднем в два раза медленнее выполняет обучение на одном баче: **132.7мс** против **65.17мс** для `SimpleCNN`



