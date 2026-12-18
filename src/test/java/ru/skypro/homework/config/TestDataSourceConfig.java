package ru.skypro.homework.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

import javax.sql.DataSource;

/**
 * Конфигурация для тестов с H2 in-memory БД.
 * Заменяет PostgreSQL на H2 для интеграционных тестов.
 */
@TestConfiguration
public class TestDataSourceConfig {

    /**
     * Создаёт H2 DataSource для тестов.
     * @return встроенная H2 база данных
     */
    @Bean
    @Primary
    public DataSource dataSource() {
        return new EmbeddedDatabaseBuilder()
                .setType(EmbeddedDatabaseType.H2)
                .setName("testdb")
                .addScript("classpath:schema.sql")
                .build();
    }
}
