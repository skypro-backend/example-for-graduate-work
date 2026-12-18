package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * DTO с краткой информацией об объявлении.
 */
@Data
@Schema(description = "Объявление")
public class Ad {

    /** ID объявления */
    @Schema(description = "id объявления")
    private Integer pk;

    /** ID автора объявления */
    @Schema(description = "id автора объявления")
    private Integer author;

    /** Ссылка на картинку объявления */
    @Schema(description = "ссылка на картинку объявления")
    private String image;

    /** Цена объявления */
    @Schema(description = "цена объявления")
    private Integer price;

    /** Заголовок объявления */
    @Schema(description = "заголовок объявления")
    private String title;
}
