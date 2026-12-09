package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.Size;

@Data
@Schema(description = "Данные для создания или обновления комментария")
/**
 * DTO (Data Transfer Object) для передачи данных о [суть объекта, например: "пользователе"].
 * Используется в REST API.
 */
public class CreateOrUpdateComment {

    @Schema(description = "текст комментария", minLength = 8, maxLength = 64)
    @Size(min = 8, max = 64)
    private String text;
}