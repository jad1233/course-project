# Course Project — Microservices Architecture

## Описание проекта

Данный проект представляет собой мульти-модульную микросервисную систему, реализованную в рамках лабораторных работ по дисциплине архитектурное проектирование.

Система включает несколько сервисов:

- user-service — управление пользователями (CRUD REST API)
- notification-service — сервис уведомлений
- balance-service — управление балансом пользователя

В проекте реализованы:

- Microservices
- REST API
- Docker Compose
- CQRS
- Event Sourcing
- Monitoring

---

## Используемые технологии

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Redis / KeyDB
- RabbitMQ
- Axon Framework
- Axon Server
- Prometheus
- Grafana
- Swagger
- Docker

---

## Архитектура проекта

- user-service — работа с пользователями
- notification-service — уведомления
- balance-service — CQRS + Event Sourcing
- shared-contract — общие контракты

---

## Запуск проекта

cd dockercompose

docker compose up -d

---

## Доступные сервисы

User Service Swagger:  
http://localhost:8080/swagger-ui/index.html

Balance Service Swagger:  
http://localhost:8081/swagger-ui/index.html

RabbitMQ:  
http://localhost:15672

Grafana:  
http://localhost:3000

Prometheus:  
http://localhost:9090

Axon Server:  
http://localhost:8024

---

## Реализованный функционал

### User Service

- Создание пользователя
- Получение пользователя
- Обновление пользователя
- Удаление пользователя

### Balance Service

- Создание баланса
- Пополнение баланса
- Списание средств
- Просмотр текущего баланса
- Просмотр истории операций

---

## CQRS + Event Sourcing

- Command API для записи
- Query API для чтения
- Хранение событий в Axon Server
- Восстановление состояния через события

---

## Автор

Студенческий проект в рамках курсовой работы.
