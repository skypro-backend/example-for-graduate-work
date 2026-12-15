package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
/**
 * DTO для создания или обновления комментария.
 */
@Data
@Schema(description = "Данные для создания/обновления комментария")

public class CreateOrUpdateComment {
    @Schema(description = "текст комментария", minLength = 8, maxLength = 64, example = "Отличный телефон!")
    private String text;
}