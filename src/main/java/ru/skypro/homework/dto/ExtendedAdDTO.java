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
@Schema(description = "Полная информация об объявлении")
/** Расширенное DTO объявления с данными автора и списком комментариев. */
public class ExtendedAdDTO {

    @Schema(description = "ID объявления", example = "1")
    private Integer pk;

    @Schema(description = "Имя автора объявления", example = "Иван")
    private String authorFirstName;

    @Schema(description = "Фамилия автора объявления", example = "Иванов")
    private String authorLastName;

    @Schema(description = "Описание объявления", example = "Новый велосипед")
    private String description;

    @Schema(description = "Логин автора объявления", example = "ivan@example.com")
    private String email;

    @Schema(description = "Ссылка на картинку объявления", example = "/ads/1/image")
    private String image;

    @Schema(description = "Телефон автора объявления", example = "+7(900)123-45-67")
    private String phone;

    @Schema(description = "Цена объявления", example = "5000")
    private Integer price;

    @Schema(description = "Заголовок объявления", example = "Продам велосипед")
    private String title;
}