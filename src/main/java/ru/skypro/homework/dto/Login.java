package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * DTO для авторизации пользователя.
 */
@Data
@Schema(description = "Объект авторизации пользователя")
public class Login {

    /** Пароль пользователя */
    @NotBlank(message = "password cannot be blank")
    @Size(min = 8, max = 16)
    @Schema(description = "пароль", minLength = 8, maxLength = 16)
    private String password;

    /** Логин пользователя */
    @NotBlank(message = "username cannot be blank")
    @Size(min = 4, max = 32)
    @Schema(description = "логин", minLength = 4, maxLength = 32)
    private String username;
}
