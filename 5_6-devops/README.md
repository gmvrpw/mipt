# DevOps

*Семестры 5–6 в ВШПИ МФТИ.*

Сборник домашних работ курса DevOps. Каждая папка — самостоятельная работа
на свою технологию: Docker, Ansible, Kubernetes, GitLab CI. Внутри лежат
манифесты / плейбуки / Dockerfile'ы и README с командами запуска и
проверки.

## Стек

- Docker / Docker Compose
- Ansible (плейбуки и роли)
- Kubernetes: manifests, kustomize, Helm, RBAC, Ingress, HPA, PVC + NFS
- GitLab CI

## Работы

| Папка | Тема | README |
| --- | --- | --- |
| [`docker-1`](./docker-1) | Multistage-сборка контейнера для Node.js + Express приложения | [README](./docker-1/README.md) |
| [`docker-2`](./docker-2) | Стенд из счётчика (backend + frontend + nginx) через `docker compose` | — |
| [`ansible-1`](./ansible-1) | Плейбук на создание пользователя/группы и установку SSH-ключа | [README](./ansible-1/README.md) |
| [`ansible-2`](./ansible-2) | Роль `nginx` для деплоя виртуальных хостов с TLS | [README](./ansible-2/README.md) |
| [`gitlab-ci-1`](./gitlab-ci-1) | Пример `.gitlab-ci.yml` | — |
| [`kube-1`](./kube-1) | Базовые Deployment'ы: httpd и Redis с ConfigMap и Secret | [README](./kube-1/README.md) |
| [`kube-2`](./kube-2) | PostgreSQL с PVC поверх NFS-хранилища, проверка персистентности | [README](./kube-2/README.md) |
| [`kube-3`](./kube-3) | RBAC: Role, RoleBinding, ServiceAccount | [README](./kube-3/README.md) |
| [`kube-4`](./kube-4) | Ingress + cert-manager (Let's Encrypt) | [README](./kube-4/README.md) |
| [`kube-5`](./kube-5) | Kustomize (dev/prod overlays) и Helm-чарт | [README](./kube-5/README.md) |
| [`kube-6`](./kube-6) | Отладка сломанного сервиса: разбор и фикс | [README](./kube-6/README.md) |
| [`kube-7`](./kube-7) | HorizontalPodAutoscaler и Node Affinity | [README](./kube-7/README.md) |

Подробности про команды деплоя и ожидаемые результаты — в README соответствующей
работы. У `ansible-1` и `ansible-2` рядом лежит `REPORT.md` с отчётом по запуску.
