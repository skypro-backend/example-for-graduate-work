package ru.skypro.homework.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@NoArgsConstructor
/** DTO для создания или обновления комментария. */
public class CreateOrUpdateCommentDTO {

    @NotBlank
    @Size(min = 8, max = 1000)
    private String text;
}