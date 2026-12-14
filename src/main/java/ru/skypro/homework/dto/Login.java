package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Запрос на авторизацию пользователя")
public class Login {

    @Schema(description = "Логин", example = "ivan",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 4, max = 32)
    private String username;

    @Schema(description = "Пароль", example = "password123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 8, max = 16)
    private String password;
}