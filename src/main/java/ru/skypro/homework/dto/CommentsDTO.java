package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Список комментариев с общим количеством")
/** DTO списка комментариев с общим количеством. */
public class CommentsDTO {

    @Schema(description = "Общее количество комментариев", example = "5")
    private Integer count;

    @Schema(description = "Список комментариев")
    private List<CommentDTO> results;
}