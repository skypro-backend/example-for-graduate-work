package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.Size;

@Data
@Schema(description = "Данные для авторизации")
/**
 * DTO (Data Transfer Object) для передачи данных о [суть объекта, например: "пользователе"].
 * Используется в REST API.
 */
public class Login {
    @Schema(description = "логин", minLength = 4, maxLength = 32)
    @Size(min = 4, max = 32)
    private String username;

    @Schema(description = "пароль", minLength = 8, maxLength = 16)
    @Size(min = 8, max = 16)
    private String password;
}