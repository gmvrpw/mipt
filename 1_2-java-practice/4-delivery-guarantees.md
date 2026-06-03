# Что это?
Реализация гарантии доставки **at most once** между **4-delivery-guarantees-producer** и **4-delivery-guarantees-consumer**

Использует:
* **Producer**
    * Таймаут 5 секунд на REST запросы к **Consumer**
    * Синхронный Retry (3 попытки)
* **Consumer**
    * Дедупликация сообщений с использованием реляционной базы данных Postgres
# Что оно умеет?
## Создание новых запросов
```console
curl -X POST http://${PRODUCER_IP}:${PRODUCER_PORT}/problem -H "Content-Type: application/json" -d '{"author": "Я", "text": "Мой текст"}'  
```
```json
HTTP STATUS 200
{}
```


# Как это запустить?
## 1. Установите Docker и Docker Compose

Скачайте Docker и Docker Compose [с официального сайта](https://www.docker.com/)

## 2. Склонируйте исходный код
```console
git clone https://github.com/gmvrpw/mipt-java-practice.git -b 4-delivery-guarantees
```

## 3. Запустите Docker Compose с необходимой конфигурацией
### Linux
```console
sudo docker compose -f 4-delivery-guarantees-docker-compose.yml up [-d]
```

## 4. Это все!