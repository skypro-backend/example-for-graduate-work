package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * DTO с пакетом комментариев (пагинация).
 */
@Data
@Schema(description = "Пакет комментариев")
public class Comments {

    /** Общее количество комментариев */
    @Schema(description = "общее количество комментариев")
    private Integer count;

    /** Список комментариев */
    @Schema(description = "список комментариев")
    private List<Comment> results;
}
