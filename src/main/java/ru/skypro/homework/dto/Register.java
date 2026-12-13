package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Запрос на регистрацию пользователя")
public class Register {

    @Schema(description = "Логин", example = "ivan",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 4, max = 32)
    private String username;

    @Schema(description = "Пароль", example = "password123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 8, max = 16)
    private String password;

    @Schema(description = "Имя", example = "Иван",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 2, max = 16)
    private String firstName;

    @Schema(description = "Фамилия", example = "Иванов",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 2, max = 16)
    private String lastName;

    @Schema(description = "Телефон", example = "+7(900)123-45-67",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    private String phone;

    @Schema(description = "Роль", example = "USER",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Role role;
}