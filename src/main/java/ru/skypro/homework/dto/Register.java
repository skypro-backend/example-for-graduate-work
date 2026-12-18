package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * DTO для регистрации нового пользователя.
 */
@Data
@Schema(description = "Объект регистрации пользователя")
public class Register {

    /** Логин пользователя */
    @Schema(description = "логин", minLength = 4, maxLength = 32)
    private String username;

    /** Пароль пользователя */
    @Schema(description = "пароль", minLength = 8, maxLength = 16)
    private String password;

    /** Имя пользователя */
    @Schema(description = "имя пользователя", minLength = 2, maxLength = 16)
    private String firstName;

    /** Фамилия пользователя */
    @Schema(description = "фамилия пользователя", minLength = 2, maxLength = 16)
    private String lastName;

    /** Телефон пользователя */
    @Schema(description = "телефон пользователя", pattern = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    private String phone;

    /** Роль пользователя */
    @Schema(description = "роль пользователя", example = "USER")
    private Role role;
}
