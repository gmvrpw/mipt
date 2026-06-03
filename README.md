# МФТИ ВШПИ

Я решил перенести сюда все учебные проекты и всякое разное, что было мной сделано в рамках обучения в
**Высшей школе программной инженерии Московского физико-технического института**.

## Проекты

| Проект | Семестр | Тема | Стек |
| --- | --- | --- | --- |
| [`1-analytic-ui`](./1-analytic-ui) | 1 | Семестровый: фронт для сервиса-аналога Google Analytics / Я.Метрики (подключение сайта, события-триггеры, статистика) | React 18, Redux Toolkit, styled-components |
| [`1_2-java-practice`](./1_2-java-practice) | 1–2 | Практики по Java: RabbitMQ-коммуникация, обратная совместимость API, гарантии доставки, Transactional Outbox | Java, Spring, RabbitMQ, PostgreSQL, Docker Compose |
| [`2-exchange-rate-aggregator-ui`](./2-exchange-rate-aggregator-ui) | 2 | Семестровый: фронт для агрегатора биржевых курсов (поиск тикера, сравнение цен у разных бирж, графики) | SolidJS, TypeScript, Vite, ApexCharts |
| [`2-how-to-learn`](./2-how-to-learn) | 2 | Курс фронтенд-разработки: лендинг про методы обучения | HTML5, CSS3, BEM |
| [`2-mesto-project-bootcamp`](./2-mesto-project-bootcamp) | 2 | Курс фронтенд-разработки: мини-соцсеть с фотокарточками мест | HTML5, CSS3, JS, Webpack, BEM |
| [`2-russian-travel`](./2-russian-travel) | 2 | Курс фронтенд-разработки: лендинг про путешествия по России | HTML5, CSS3, BEM |
| [`3-react-burger`](./3-react-burger) | 3 | Курс React: конструктор бургеров с DnD, авторизацией и лентой заказов | React 18, TypeScript, Redux Toolkit, react-dnd |
| [`4-flutter_news`](./4-flutter_news) | 4 | Курс Flutter: мобильное приложение-агрегатор новостей (NewsAPI, тёмная тема, избранное) | Flutter, flutter_bloc, get_it + injectable, freezed |
| [graph-tools/dag-web-tools](https://github.com/graph-tools/dag-web-tools) | 4–6 | Семестровый: веб-инструменты для работы с DAG | Typescript, React, xyflow |
| [`5_6-devops`](./5_6-devops) | 5–6 | Курс DevOps: домашки по Docker, Ansible, Kubernetes (kustomize/helm, RBAC, Ingress, HPA), GitLab CI | Docker, Ansible, Kubernetes, Helm, Kustomize |
| [`7-cv`](./7-cv) | 7 | Курс Computer Vision: ViT-Tiny, DETR, Stable Diffusion XL для балансировки датасета | PyTorch, HuggingFace, Albumentations, TensorBoard |
| [`7-java-decision-tree`](./7-java-decision-tree) | 7 | Госэкзамен: классификационное решающее дерево на Java с нуля, Gini/Entropy, демо на Titanic | Java, Gradle, opencsv |

## Всякое разное

Небольшие сторонние штуки, которые делал по дороге: 

- **[t15i/semver-bump-action](https://github.com/t15i/semver-bump-action)** —
  собственный GitHub Action: автоматически поднимает SemVer-версию релиза
  на основании лейблов PR.
- **xyflow** — фикс бага в библиотеке React/Svelte-flow:
  [PR #4834](https://github.com/xyflow/xyflow/pull/4834) и влитое решение
  [PR #4877](https://github.com/xyflow/xyflow/pull/4877).
- **rod-stream** — фикс бага:
  [PR #14](https://github.com/steinathan/rod-stream/pull/14).
- **Hyprland website** — фикс бага на сайте:
  [PR #128](https://github.com/hyprwm/hyprland-website/pull/128).
