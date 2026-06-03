# Что оно умеет?
## Создание новых запросов
```console
curl -X POST http://${MANAGER_IP}:${MANAGER_PORT}/problem -H "Content-Type: application/json" -d '{"problem": "Горят дедлайны по курсу java"}'  
```
```json
{
  "id": 1,
  "status": "OPENED",
  "problem": "Горят дедлайны по курсу java",
  "solution": null
}
```
## Проверка состояния ранее созданных запросов
```console
curl GET http://${MANAGER_IP}:${MANAGER_PORT}/problem/<id проблемы>
```
1. Проблема ожидает решения:
```json
{
  "id": 1,
  "status": "OPENED",
  "problem": "Горят дедлайны по курсу java",
  "solution": null
}
```
2. Проблема решена:
```json
{
  "id": 1,
  "status": "SOLVED",
  "problem": "Горят дедлайны по курсу java",
  "solution": "Очередное гениальное решение"
}
```

# Как это запустить?
## 1. Установите Docker и Docker Compose

Скачайте Docker и Docker Compose [с официального сайта](https://www.docker.com/)

# Из исходного кода

## 2. Склонируйте исходный код
```console
git clone https://github.com/gmvrpw/mipt-java-practice.git -b 2-rabbitmq
```

## 3. Запустите Docker Compose с необходимой конфигурацией
### Linux
```console
sudo docker compose -f 2-rabbitmq-docker-compose.yml up [-d]
```

# Из релиза

## 2. Скачайте релиз 2-rabbitmq и распакуйте его
### Linux
```console
unzip 2-rabbitmq.zip
ls 2-rabbitmq
```

## 3. Запустите Docker Compose
### Linux
```console
sudo docker compose up [-d]
```

## 4. Готово!
Воспользуйтесь запросами из **"Что оно умеет?"** и решите все ваши проблемы :)