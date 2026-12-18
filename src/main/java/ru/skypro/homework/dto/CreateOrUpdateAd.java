package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * DTO для создания или обновления объявления.
 */
@Data
@Schema(description = "Создание или обновление объявления")
public class CreateOrUpdateAd {

    /** Заголовок объявления */
    @NotBlank(message = "title cannot be blank")
    @Size(min = 4, max = 32)
    @Schema(description = "заголовок объявления", minLength = 4, maxLength = 32)
    private String title;

    /** Цена объявления */
    @Schema(description = "цена объявления", minimum = "0", maximum = "10000000")
    private Integer price;

    /** Описание объявления */
    @NotBlank(message = "description cannot be blank")
    @Size(min = 8, max = 64)
    @Schema(description = "описание объявления", minLength = 8, maxLength = 64)
    private String description;
}
