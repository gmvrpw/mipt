# Flutter News

*Семестр 4 в ВШПИ МФТИ.*

Учебный проект курса «Flutter». Мобильное приложение для просмотра
новостей: лента из публичного API, поиск, фильтр по языку, избранное с
локальным кэшем.

<p float="left">
  <img src="./preview/home.jpg" width="220" />
  <img src="./preview/search_google.jpg" width="220" />
  <img src="./preview/search_apple.jpg" width="220" />
  <img src="./preview/language_filter.jpg" width="220" />
</p>

## Что внутри

- Получение новостей из [NewsAPI](https://newsapi.org/).
- Светлая/тёмная тема.
- Hero-анимации и Sliver-шапка с эффектом сворачивания.
- Поиск и фильтр по языку.
- Избранное с сохранением через `localstore`.
- Открытие оригинальной статьи в источнике (`url_launcher`).
- Кэширование картинок (`cached_network_image`).

## Стек

- Flutter / Dart (`>=3.2.6 <4.0.0`)
- State-management: `flutter_bloc`
- DI: `get_it` + `injectable`
- Модели: `freezed` + `json_serializable`
- HTTP: пакет `http`
- Локальное хранилище: `localstore`

Сборка и линт настроены в CI (`.github/`).

## Запуск

```shell
flutter pub get
dart run build_runner build --delete-conflicting-outputs   # генерация freezed/injectable/json
flutter run
```

Тесты:

```shell
flutter test
```

## Реализованные задания

### Задание 1
- [x] Светлая/тёмная тема
- [x] Получение данных из API
- [x] Модели через `freezed`
- [x] Отдельный экран превью статьи и переход в источник
- [x] Кэширование изображений
- [ ] Бесконечная лента
- [ ] Интернационализация

### Задание 2
- [x] Сохранение избранного
- [x] Управление состоянием через `flutter_bloc`
- [x] Разделение на слои и декомпозиция логики
- [x] DI
- [ ] Unit-тест ключевой функции
- [ ] Интеграционные / виджет-тесты

### Задание 3
- [x] Hero-анимации и `Animated*` виджеты
- [x] Sliver-шапка
- [x] Фильтр по поиску и языку
- [x] Анимация добавления в избранное
- [x] Проверки и сборка на CI
