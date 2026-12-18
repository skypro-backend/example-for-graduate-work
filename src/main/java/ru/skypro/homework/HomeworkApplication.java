package ru.skypro.homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа в Spring Boot приложение.
 * Запускает приложение управления объявлениями.
 */
@SpringBootApplication
public class HomeworkApplication {
  /**
   * Точка входа в приложение.
   * @param args аргументы командной строки
   */
  public static void main(String[] args) {
    SpringApplication.run(HomeworkApplication.class, args);
  }
}
