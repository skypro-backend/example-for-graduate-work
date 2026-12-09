markdown
![Java](https://img.shields.io/badge/Java-17-orange)
# Платформа по перепродаже вещей — Backend

## Описание проекта
Backend-часть платформы для размещения объявлений о продаже вещей. 
Реализована авторизация и аутентификация пользователей, роли USER и ADMIN, 
CRUD-операции для объявлений и комментариев, а также загрузка и отдача картинок.

## Технологии
- **Java 17**
- **Spring Boot 2.7.15**
- **Spring Security** (Basic Auth)
- **Spring Data JPA**
- **PostgreSQL** (база данных)
- **Liquibase** (миграции)
- **MapStruct** (маппинг Entity <-> DTO)
- **Springdoc OpenAPI** (Swagger UI)
- **Lombok**

## Как запустить
1. Установите PostgreSQL и создайте базу данных `avito_db`.
2. В файле `src/main/resources/application.properties` укажите свои логин и пароль к БД.
3. Запустите приложение:
   ```bash
   mvn spring-boot:run
4. Откройте Swagger UI: http://localhost:8080/swagger-ui/index.html
5. Для работы с фронтендом запустите Docker:
```bash
docker run -p 3000:3000 --rm ghcr.io/dmitry-bizin/front-react-avito:v1.21
```
Фронтенд будет доступен по адресу http://localhost:3000.

Автор
Юрий Пеганов