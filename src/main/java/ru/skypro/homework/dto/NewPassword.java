package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
/**
 * DTO для смены пароля (текущий и новый пароль).
 */
@Data
@Schema(description = "Смена пароля")

public class NewPassword {

    @Schema(description = "текущий пароль", minLength = 8, maxLength = 16, example = "oldPass123")
    private String currentPassword;

    @Schema(description = "новый пароль", minLength = 8, maxLength = 16, example = "newPass123")
    private String newPassword;
}