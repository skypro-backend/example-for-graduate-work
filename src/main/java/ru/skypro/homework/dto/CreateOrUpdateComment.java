package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@Schema(description = "DTO для создания/обновления комментария")
public class CreateOrUpdateComment {

    @NotBlank
    @Size(min = 8, max = 64)
    @Schema(description = "текст комментария", minLength = 8, maxLength = 64, requiredMode = Schema.RequiredMode.REQUIRED)
    private String text;
}