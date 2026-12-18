package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * DTO с пакетом объявлений (пагинация).
 */
@Data
@Schema(description = "Пакет объявлений")
public class Ads {

    /** Общее количество объявлений */
    @Schema(description = "общее количество объявлений")
    private Integer count;

    /** Список объявлений */
    @Schema(description = "список объявлений")
    private List<Ad> results;
}
