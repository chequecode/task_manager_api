# CRUD REST API трекера задач

###

Проект CRUD API для сервиса трекинга задач, создан с использованием Spring Boot на языке Java. Поддерживает все CRUD операции: создание, обновление, удаление и получение данных для следующих сущностей: пользователь, задание, проект.

### Сущности:

- User: информация о пользователе, его статусе в компании, его задачах.
- Task: информация о задаче, в каком проекте оно находится и за каким пользователем закреплено.
- Project: информация о проекте и содержащихся в нем задачах.

## Установка

### Требования

- Java 21 и выше
- Gradle
- PostgreSQL
- Spring Boot 4.0.0
- Spring Data JPA

### Клонирование репозитория

Склонируйте этот репозиторий на ваш компьютер:

```bash
https://github.com/chequecode/stream_app_api.git
```

## Установка базы данных

Настройте параметры связи в файле application.properties:

```bash
spring.application.name=streamapi
spring.datasource.url=jdbc:postgresql://localhost:5432/your_db_name
spring.datasource.username=your_username
spring.datasource.password=your_db_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```
