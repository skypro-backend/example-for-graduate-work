package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;
/**
 * DTO со списком комментариев и их количеством.
 */
@Data
@Schema(description = "Список комментариев")

public class Comments {
    @Schema(description = "общее количество комментариев", example = "5")
    private Integer count = 0;

    @Schema(description = "список комментариев")
    private List<Comment> results = new ArrayList<>();
}