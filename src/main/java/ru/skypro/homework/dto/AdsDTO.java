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
@Schema(description = "Список объявлений с общим количеством")
/** DTO списка объявлений с общим количеством. */
public class AdsDTO {

    @Schema(description = "Общее количество объявлений", example = "100")
    private Integer count;

    @Schema(description = "Список объявлений")
    private List<AdDTO> results;
}