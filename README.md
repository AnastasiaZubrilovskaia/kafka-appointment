# Kafka

Проект состоит из:
- API Service (Spring Boot)  
- Data Service (Spring Boot)  
- базы данных PostgreSQL  
- брокера сообщений Kafka  
- миграций Flyway

Каждый компонент запускается в отдельном Docker-контейнере и взаимодействует внутри Docker-сети.

## 1. Функциональность

1) Создание записи на приём  
- Пользователь отправляет запрос через API Service  
- Данные отправляются в Kafka topic appointments  
- Data Service читает сообщения из Kafka и сохраняет в базу данных  
2) Поиск записей  
- Получение всех записей из базы данных через Data Service  
3) Отчёты  
- Количество записей по дням и врачам  
- Топ-10 врачей по количеству записей  
- Топ-10 пациентов по количеству записей

Отчёты формируются в Data Service с использованием SQL-агрегаций.

## 2. Архитектура

1) API Service — внешний HTTP API  
- принимает запросы от клиента  
- отправляет данные в Kafka  
- запрашивает данные и отчёты у Data Service  
2) Data Service — обработка и хранение данных  
- читает сообщения из Kafka  
- сохраняет данные в PostgreSQL  
- формирует отчёты    
3) Kafka — брокер сообщений  
- передача данных между сервисами  
4) PostgreSQL — хранение данных  
- таблицы: appointments, doctors, patients

## 3.Технологии  
- Java 21  
- Spring Boot  
- Spring Kafka  
- PostgreSQL 15  
- Kafka (Confluent)  
- Flyway  
- Maven  
- Docker + Docker Compose  
- Lombok

## 4. База данных и миграции

Используется PostgreSQL. Таблицы:  
- doctors  
- patients  
- appointments (с внешними ключами на doctors и patients)

Миграции выполняются через Flyway. При запуске контейнеров применяются автоматически.

## 5. Kafka

Используется topic: appointments

Поток данных:  
API Service отправляет AppointmentRequest в Kafka.  
Kafka хранит сообщение.  
Data Service consumes message.  
Data Service сохраняет в PostgreSQL.

## 6. Переменные окружения

Файл `.env` (не хранится в репозитории):

```
POSTGRES_DB=appointments
POSTGRES_USER=<db_user>
POSTGRES_PASSWORD=<db_password>

SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/appointments
SPRING_DATASOURCE_USERNAME=<db_user>
SPRING_DATASOURCE_PASSWORD=<db_password>

KAFKA_BOOTSTRAP_SERVERS=kafka:9092
```

## 7. Запуск проекта
Из корня проекта нужно выполнить команды:

1) Собираем и запускаем контейнеры:
```
docker compose up --build
```
2) Чтобы остановить и удалить контейнеры, сеть (данные БД не теряются):
```
docker-compose down
```
3) Полное удаление контейнеров(БД сбрасывается):
```
docker-compose down -v
```

4) Чтобы пересобрать полностью:
```
docker-compose down
docker-compose up --build
```
5) Чтобы просто остановить (не удаляя):
```
docker-compose stop
```
6) После обычной остановки запустить снова:
```
docker-compose start
```

## 8. API  
API Service (8080)  
- Создание записи:  
`POST http://localhost:8080/appointments`

- Поиск:  
`GET http://localhost:8080/appointments/search`

- Отчёты:
```  
GET http://localhost:8080/appointments/reports/by-days  
GET http://localhost:8080/appointments/reports/top-doctors  
GET http://localhost:8080/appointments/reports/top-patients
```

## 9. Особенности реализации  
- Kafka используется для асинхронной передачи данных  
- API Service не работает с БД напрямую  
- Data Service полностью отвечает за хранение и аналитику  
- отчёты строятся через SQL GROUP BY 
