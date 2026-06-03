# Stellar Burger

*Семестр 3 в ВШПИ МФТИ.*

Учебный проект курса «React-разработчик». Конструктор бургеров: набираем
состав drag-and-drop'ом, оформляем заказ, авторизуемся, смотрим историю.

## Что внутри

- Лента ингредиентов и состав бургера с drag-and-drop (`react-dnd`).
- Модалки ингредиента и созданного заказа.
- Авторизация: регистрация, логин, восстановление пароля, защищённые маршруты.
- Лента заказов (общая и личная) — поверх клиентского состояния.
- Глобальный стейт на Redux Toolkit + thunks; API yandex-практикумовского
  учебного бэкенда.

## Стек

- React 18, React Router
- TypeScript
- Redux Toolkit, redux-thunk
- `react-dnd` + HTML5 backend
- `@ya.praktikum/react-developer-burger-ui-components`
- Create React App

## Запуск

```shell
npm install
npm start    # dev-сервер на http://localhost:3000
npm test     # тесты CRA в watch-режиме
npm run build
```
