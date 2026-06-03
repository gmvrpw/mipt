# Что оно умеет?
## Получение пользователей
> API реализует [обратную совместимость](https://en.wikipedia.org/wiki/Backward_compatibility)
> 
## API v1
1. login не пустой — возвращает по like-строке
```console
curl -X GET http://${HOST}/users?login="someLikeLogin%"
```
```json
{
  "users": [
    "someLikeLogin",
    "someLikeLogin1",
    "someLikeLogin2",
    "someLikeLogin3"
  ]
}
```
2. login пустой — возвращает всех пользователей
```console
curl -X GET http://${HOST}/users?login="someLikeLogin%"
```
```json
{
  "users": [
    ...
    ...
    "someLikeLogin",
    "someLikeLogin1",
    "someLikeLogin2",
    "someLikeLogin3",
    ...
    ...
  ]
}
```

## API v2

При тех же входных данных добавляет массив с более подробной информацией о найденых пользователях.
```console
curl -X GET http://${HOST}/users"
```

```json
{
  "users": [
    ...
    ...
    "someLikeLogin",
    "someLikeLogin1",
    "someLikeLogin2",
    ...
    ...
  ],
  "totalCount": 23
}
```

## API v3

При тех же входных данных добавляет массив с более подробной информацией о найденых пользователях (users — deprecated). 
```console
curl -X GET http://${HOST}/users"
```

```json
{
  "users": [
    ...
    ...
    "someLikeLogin",
    ...
    ...
  ],
  "usersV2": [
    ...
    ...
    {
      "login": "someLikeLogin",
      "name": "someLikeUserName",
      "lastName": "someLikeUserLastName",
      "middleName": "someLikeUserMiddleName"
    },
    ...
    ...
  ],
  "totalCount": 23
}
```

## API v4

Добавляет возможность использовать [regex](https://www.postgresql.org/docs/current/functions-matching.html) выражения вместо like-строк (like-строки — deprecated)
```console
curl -X GET http://${HOST}/users?login="otherLikeLogin"&loginV2="someLikeLogin"
```

```json
{
  "users": [
    "someLikeLogin"
  ],
  "usersV2": [
    {
      "login": "someLikeLogin",
      "name": "someLikeUserName",
      "lastName": "someLikeUserLastName",
      "middleName": "someLikeUserMiddleName"
    }
  ],
  "totalCount": 23
}
```

## API v5

Добавляет возможность использовать другие способы фильтрации с логической связкой "И":
* lastName
* диапозону возраста (ageStarts, ageEnds) 
```console
curl -X GET http://${HOST}/users?loginV2="someLikeLogin&ageStarts=10"
```