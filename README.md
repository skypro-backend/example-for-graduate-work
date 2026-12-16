# Площадка для перепродажи вещей — Backend

Дипломный проект по курсу «Java-разработчик».

## Технологии
- Java 17, Spring Boot 2.7
- Spring Web, Spring Data JPA, Spring Security (Basic Auth)
- PostgreSQL
- Flyway (миграции)
- MapStruct (маппинг Entity ↔ DTO)
- Lombok
- Bean Validation
- Swagger UI (springdoc-openapi)

## Функционал
- Регистрация и авторизация пользователей (роли USER / ADMIN)
- CRUD объявлений и комментариев
- Проверка прав: пользователь может редактировать/удалять только свои объявления и комментарии, админ — любые
- Загрузка и отдача картинок объявлений и аватарок пользователей

## Запуск
1. Установить PostgreSQL, создать базу `postgres`.
2. Прописать в `application.properties`:
     spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
     spring.datasource.username=postgres
     spring.datasource.password=qwerty123
3. Запустить приложение: `mvn spring-boot:run` или через IntelliJ.
4. Swagger UI: `http://localhost:8080/swagger-ui.html`

## Тесты
`mvn test`