package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * DTO с информацией о комментарии.
 */
@Data
@Schema(description = "Комментарий")
public class Comment {

    /** ID комментария */
    @Schema(description = "id комментария")
    private Integer pk;

    /** ID автора комментария */
    @Schema(description = "id автора комментария")
    private Integer author;

    /** Ссылка на аватар автора комментария */
    @Schema(description = "ссылка на аватар автора комментария")
    private String authorImage;

    /** Имя создателя комментария */
    @Schema(description = "имя создателя комментария")
    private String authorFirstName;

    /** Дата и время создания комментария (timestamp в миллисекундах) */
    @Schema(description = "дата и время создания комментария в миллисекундах с 01.01.1970")
    private Long createdAt;

    /** Текст комментария */
    @Schema(description = "текст комментария")
    private String text;
}
