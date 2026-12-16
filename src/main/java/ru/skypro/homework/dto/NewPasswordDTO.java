package ru.skypro.homework.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@NoArgsConstructor
/** DTO для смены пароля: текущий и новый. */
public class NewPasswordDTO {

    @NotBlank
    @Size(min = 4, max = 20)
    private String currentPassword;

    @NotBlank
    @Size(min = 4, max = 20)
    private String newPassword;
}