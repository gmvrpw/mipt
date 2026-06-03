# Java Practice

*Семестры 1–2 в ВШПИ МФТИ.*

Сборник практических работ по курсу «Java Developer». Каждый подмодуль —
самостоятельное упражнение на распределённую коммуникацию и надёжность
сервисов: брокеры сообщений, эволюция API, гарантии доставки, паттерн
Transactional Outbox.

Мульти-проект Gradle, корневой `settings.gradle` собирает все подпроекты под
именем `mipt-java-practice`.

## Подпроекты

| Модуль | Что демонстрирует | Документация |
| --- | --- | --- |
| `2-rabbitmq-manager`, `2-rabbitmq-worker` | Асинхронное взаимодействие двух сервисов через RabbitMQ: менеджер принимает HTTP-запросы и отдаёт их воркеру | [2-rabbitmq.md](./2-rabbitmq.md) |
| `3-backward-compatibility` | Эволюция REST API c сохранением обратной совместимости (v1…v5) | [3-backward-compatibility.md](./3-backward-compatibility.md) |
| `4-delivery-guarantees-producer`, `4-delivery-guarantees-consumer` | Гарантия доставки *at most once*: таймауты, синхронный retry на producer'е и дедупликация по PostgreSQL на consumer'е | [4-delivery-guarantees.md](./4-delivery-guarantees.md) |
| `6-transactional-outbox` | Паттерн **Transactional Outbox** для согласованной записи в БД и публикации сообщения брокеру | [6-transactional-outbox.md](./6-transactional-outbox.md) |

## Стек

- Java + Gradle (мульти-проектная сборка)
- Spring (REST-сервисы)
- RabbitMQ, PostgreSQL
- Docker, Docker Compose

## Запуск

Для каждой работы рядом лежит `docker-compose.yml` с готовой топологией. Общая
схема одинаковая:

```shell
docker compose -f <work>-docker-compose.yml up [-d]
```

Подробности — в `*.md` соответствующей работы (там же curl-примеры).
