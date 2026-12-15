FROM eclipse-temurin:17-jre
#для maven-плагина генерации
COPY openapi.yaml .

# явное указание рабочей директории
WORKDIR /app

# копирует jar файл в рабочую директорию
## ARG JAR_FILE позволит при необходимости переопределить путь к JAR-файлу при сборке
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Открываем порт (для информации)
EXPOSE 8080

# команда запуска
ENTRYPOINT ["java","-jar","/app.jar"]