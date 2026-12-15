package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;
/**
 * DTO со списком объявлений и их количеством.
 */
@Data
@Schema(description = "Список объявлений")

public class Ads {
    @Schema(description = "общее количество объявлений", example = "10")
    private Integer count = 0;

    @Schema(description = "список объявлений")
    private List<Ad> results = new ArrayList<>();
}