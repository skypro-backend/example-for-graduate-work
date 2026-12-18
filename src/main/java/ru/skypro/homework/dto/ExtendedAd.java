package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * DTO с детальной информацией об объявлении и контактами автора.
 */
@Data
@Schema(description = "Детальная информация об объявлении")
public class ExtendedAd {

    /** ID объявления */
    @Schema(description = "id объявления")
    private Integer pk;

    /** Имя автора объявления */
    @Schema(description = "имя автора объявления")
    private String authorFirstName;

    /** Фамилия автора объявления */
    @Schema(description = "фамилия автора объявления")
    private String authorLastName;

    /** Описание объявления */
    @Schema(description = "описание объявления")
    private String description;

    /** Логин (email) автора объявления */
    @Schema(description = "логин автора объявления")
    private String email;

    /** Ссылка на картинку объявления */
    @Schema(description = "ссылка на картинку объявления")
    private String image;

    /** Телефон автора объявления */
    @Schema(description = "телефон автора объявления")
    private String phone;

    /** Цена объявления */
    @Schema(description = "цена объявления")
    private Integer price;

    /** Заголовок объявления */
    @Schema(description = "заголовок объявления")
    private String title;
}
