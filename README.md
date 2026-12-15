# Ads-Online — платформа по перепродаже вещей

Бэкенд для площадки по перепродаже вещей (аналог Avito). Проект выполнен в рамках дипломной работы по профессии Java-разработчик.

## Описание

Приложение реализует:
- регистрацию и авторизацию пользователей (Basic Auth);
- распределение ролей (USER, ADMIN);
- CRUD-операции для объявлений и комментариев;
- проверку прав: пользователь может редактировать и удалять только свои объявления и комментарии, администратор — все;
- загрузку и отдачу картинок (аватары и картинки объявлений) через файловую систему;
- документацию API через Swagger (springdoc-openapi-ui).

## Используемые технологии

- **Java 11**
- **Spring Boot 2.7.15**
- **Spring Security** (Basic Auth, BCrypt)
- **Spring Data JPA** + **Hibernate**
- **PostgreSQL 15**
- **Liquibase** — миграции базы данных
- **MapStruct 1.5.5** — маппинг Entity ↔ DTO
- **Lombok 1.18.38**
- **springdoc-openapi-ui 1.7.0** — Swagger-документация
- **H2** — встроенная база для тестов
- **JUnit 5 / MockMvc** — тесты
- **Docker / Docker Compose** — контейнеризация
- **React** (готовый фронтенд из ТЗ, запускается на порту 3000)

## Структура проекта

```
src/main/java/ru/skypro/homework/
├── config/        — настройки Spring (WebSecurityConfig)
├── controller/    — REST-контроллеры (Auth, User, Ads, Comment, Image)
├── dto/           — Data Transfer Objects
├── entity/        — сущности БД (UserEntity, AdsEntity, CommentEntity)
├── exception/     — обработка ошибок (GlobalExceptionHandler)
├── filter/        — фильтры запросов
├── mapper/        — MapStruct-мапперы
├── repository/    — репозитории Spring Data JPA
└── service/       — бизнес-логика + impl
```


## Модель данных

Три таблицы:
- `users` — пользователи (id, email, password, first_name, last_name, phone, role, image);
- `ads` — объявления (pk, title, price, description, image, author_id);
- `comments` — комментарии (pk, text, created_at, author_id, ads_pk).

Связи:
- один пользователь → много объявлений (`@OneToMany` / `@ManyToOne`);
- один пользователь → много комментариев;
- одно объявление → много комментариев.

Схема создаётся через Liquibase-миграции (`src/main/resources/db/changelog/`). Hibernate работает в режиме `validate`.

## Запуск проекта

### 1. Бэкенд + PostgreSQL (Docker Compose)

```bash
docker-compose up --build
```
После запуска:

бэкенд: http://localhost:8080

Swagger: http://localhost:8080/swagger-ui.html

## 2. Фронтенд (Docker)

```bash
docker run -p 3000:3000 --rm ghcr.io/dmitry-bizin/front-react-avito:v1.21
```

После запуска: http://localhost:3000

## Тесты

Запуск тестов:
```bash
mvn test
```

Написаны:
- `AdsIntegrationTest` — интеграционные тесты для объявлений
- `AuthIntegrationTest` — интеграционные тесты для авторизации
- `MapperTest` — unit-тест для MapStruct-мапперов