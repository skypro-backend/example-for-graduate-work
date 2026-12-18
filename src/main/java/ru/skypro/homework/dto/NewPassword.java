package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * DTO для обновления пароля пользователя.
 */
@Data
@Schema(description = "Объект для обновления пароля")
public class NewPassword {

    /** Текущий пароль пользователя */
    @NotBlank(message = "currentPassword cannot be blank")
    @Size(min = 8, max = 16)
    @Schema(description = "текущий пароль", minLength = 8, maxLength = 16)
    private String currentPassword;

    /** Новый пароль пользователя */
    @NotBlank(message = "newPassword cannot be blank")
    @Size(min = 8, max = 16)
    @Schema(description = "новый пароль", minLength = 8, maxLength = 16)
    private String newPassword;
}
