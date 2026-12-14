package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Данные для создания или обновления объявления")
public class CreateOrUpdateAdDTO {

    @Schema(description = "Заголовок объявления", example = "Продам велосипед",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    @Size(min = 4, max = 32)
    private String title;

    @Schema(description = "Цена объявления", example = "5000",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(0)
    @Max(10000000)
    private Integer price;

    @Schema(description = "Описание объявления", example = "Новый велосипед, катался 2 раза",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank
    @Size(min = 8, max = 64)
    private String description;
}