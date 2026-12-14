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
@Schema(description = "Запрос на обновление профиля пользователя")
public class UpdateUserDTO {

    @Schema(description = "Имя пользователя", example = "Иван",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 3, max = 10)
    private String firstName;

    @Schema(description = "Фамилия пользователя", example = "Иванов",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 3, max = 10)
    private String lastName;

    @Schema(description = "Телефон пользователя", example = "+7(900)123-45-67",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    private String phone;
}