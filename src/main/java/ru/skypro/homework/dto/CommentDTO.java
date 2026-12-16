package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Комментарий к объявлению")
/** DTO представления комментария. */
public class CommentDTO {

    @Schema(description = "ID автора комментария", example = "1")
    private Integer author;

    @Schema(description = "Ссылка на аватар автора комментария", example = "/users/1/image")
    private String authorImage;

    @Schema(description = "Имя автора комментария", example = "Иван")
    private String authorFirstName;

    @Schema(description = "Дата создания в миллисекундах с 01.01.1970", example = "1700000000000")
    private Long createdAt;

    @Schema(description = "ID комментария", example = "1")
    private Integer pk;

    @Schema(description = "Текст комментария", example = "Отличный велосипед!")
    private String text;
}