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
@Schema(description = "Запрос на смену пароля")
public class NewPasswordDTO {

    @Schema(description = "Текущий пароль", example = "oldPassword1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 8, max = 16)
    private String currentPassword;

    @Schema(description = "Новый пароль", example = "newPassword2",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Size(min = 8, max = 16)
    private String newPassword;
}