# Что это?
Реализация паттерна **Transactional Outbox**, гарантирующего сохранность сообщений при использовании дополнительной логики, в данном случае: сохранеении сообщения для передачи брокеру при создании нового пользователя.

# Что оно умеет?
## Регистрация новых пользователей
```console
curl -X POST http://${USER_SERVICE_IP}:${USER_SERVICE_PORT}/problem -H "Content-Type: application/json" -d '{"login": "gmvrpw", "password": "gmvrpwPassword"}'  
```

```json
HTTP STATUS 200
{
  "login": "gmvrpw"
}
```


# Как это запустить?
## 1. Установите Docker и Docker Compose

Скачайте Docker и Docker Compose [с официального сайта](https://www.docker.com/)

## 2. Склонируйте исходный код
```console
git clone https://github.com/gmvrpw/mipt-java-practice.git -b 6-transactional-outbox
```

## 3. Запустите Docker Compose с необходимой конфигурацией
### Linux
```console
sudo docker compose -f 6-transactional-outbox-docker-compose.yml up [-d]
```

## 4. Это все!