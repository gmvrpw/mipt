# Analytics — UI

*Семестр 1 в ВШПИ МФТИ.*

Семестровый проект: веб-интерфейс для учебного сервиса-аналога
Google Analytics / Яндекс.Метрики — подключение сайта, описание кастомных
событий-«триггеров» и просмотр накопленной статистики.

Бэкенд живёт в отдельном репозитории —
[IWillBurn/analytics_service](https://github.com/IWillBurn/analytics_service).

## Что внутри

- Регистрация «юнита» (сайта-источника) и получение JS-сниппета для встраивания.
- CRUD триггеров (событий) с параметрами и условиями.
- Просмотр собранных данных по триггерам.

Маршруты: `/` — лендинг, `/unit` — список юнитов, `/unit/:unitId/*` —
карточка юнита с вложенными разделами.

## Стек

- React 18, React Router 6
- Redux Toolkit, React Redux
- styled-components
- Create React App

## Запуск

```shell
npm install
```

Настройте адрес бэкенда в `.env.development` / `.env.production`:

```text
REACT_APP_REST_BASE_URL=http://<host>:<port>/api
REACT_APP_SCRIPTS_BASE_URL=http://<host>:<port>/api/scripts
```

```shell
npm start
```

Приложение поднимется на `http://localhost:3000`, основной раздел — `/unit`.

## Участники

- [Боярников Александр](https://github.com/gmvrpw) — фронтенд
- [Боярников Евгений](https://github.com/IWillBurn) — бэкенд
