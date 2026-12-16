package ru.skypro.homework.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
@NoArgsConstructor
/** DTO для создания или обновления объявления. */
public class CreateOrUpdateAdDTO {

    @NotBlank
    @Size(min = 1, max = 30)
    private String title;

    @NotNull
    @Min(0)
    @Max(1000000)
    private Integer price;

    @NotBlank
    @Size(min = 8, max = 1000)
    private String description;
}