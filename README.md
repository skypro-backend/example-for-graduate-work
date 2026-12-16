# Дипломный проект: Avito-подобное приложение

Backend на Spring Boot для управления объявлениями и комментариями.

## Описание проекта

Приложение реализует функционал доски объявлений:
- Регистрация и авторизация пользователей (Basic Auth, BCrypt)
- CRUD объявлений с загрузкой фотографий (хранение в БД, byte[])
- CRUD комментариев к объявлениям
- Разграничение прав: USER редактирует только свои ресурсы, ADMIN — все
- Публичный просмотр объявлений и картинок без авторизации

## Стек технологий

- Java 17 (Microsoft OpenJDK 17.0.21)
- Spring Boot 2.7.15 (Web, Data JPA / Hibernate, Security, Validation)
- PostgreSQL 15 (Docker)
- Liquibase (управление схемой через миграции)
- MapStruct 1.5.5 (маппинг Entity <-> DTO)
- Lombok
- springdoc-openapi 1.7.0 (Swagger UI)
- Maven

## Архитектура

Слоёная:
- controller — REST-эндпоинты (AdController, AuthController, CommentController, UserController)
- service / service.impl — бизнес-логика с проверкой прав владения
- repository — Spring Data JPA репозитории
- entity — JPA-сущности (Ad, Comment, User)
- dto — Data Transfer Objects
- mapper — MapStruct мапперы
- config — WebSecurityConfig, OpenApiConfig
- exception — GlobalExceptionHandler, NotFoundException
- filter — BasicAuthCorsFilter

## Запуск

### 1. Поднять PostgreSQL
    docker run -d --name pg-avito -e POSTGRES_DB=avito -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 postgres:15

### 2. Собрать и запустить приложение
    ./mvnw.cmd clean compile
    ./mvnw.cmd spring-boot:run

Приложение: http://localhost:8080
Swagger UI: http://localhost:8080/swagger-ui/index.html

### 3. Фронтенд (опционально)
    docker run -p 3000:3000 --rm ghcr.io/dmitry-bizin/front-react-avito:v1.21

Фронтенд: http://localhost:3000

## Структура БД (Liquibase, src/main/resources/db/changelog/)

- users (username, password, first_name, last_name, phone, role, avatar)
- ads (title, description, price, image, author_id, created_at)
- comments (text, author_id, ad_id, created_at)

FK: ads.author_id -> users.id; comments.author_id -> users.id; comments.ad_id -> ads.id

## Основные сценарии API

- POST /register — регистрация (роль всегда USER)
- POST /login — авторизация
- GET /ads, GET /ads/{id}, GET /ads/{id}/image — публичные
- POST /ads, PATCH /ads/{id}, DELETE /ads/{id} — только автор или ADMIN
- PATCH /users/me/image, GET /users/{userId}/image — аватар
- Комментарии: GET/POST /ads/{adId}/comments, PATCH/DELETE /ads/{adId}/comments/{commentId}

## Роли

- USER — свои объявления и комментарии
- ADMIN — все ресурсы

Создание админа через БД:
docker exec -it pg-avito psql -U postgres -d avito -c "UPDATE users SET role='ADMIN' WHERE username='admin';"

## Лицензия

Учебный проект для дипломной работы профессии Java-разработчик.
