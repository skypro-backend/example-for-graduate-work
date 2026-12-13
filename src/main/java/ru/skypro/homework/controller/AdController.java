package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.AdDTO;
import ru.skypro.homework.dto.AdsDTO;
import ru.skypro.homework.dto.CreateOrUpdateAdDTO;
import ru.skypro.homework.dto.ExtendedAdDTO;

import javax.validation.Valid;
import java.util.Collections;

import static ru.skypro.homework.Constants.AD_IMAGE_PATH;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ads")
@Tag(name = "Объявления", description = "API для работы с объявлениями")
public class AdController {

    // private final AdService adService;  // раскомментируем на Этапе III

    @Operation(summary = "Получение всех объявлений")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK")
    })
    @GetMapping
    public ResponseEntity<AdsDTO> getAllAds() {
        // TODO: реализовать на Этапе III
        return ResponseEntity.ok(new AdsDTO(0, Collections.emptyList()));
    }

    @Operation(summary = "Добавление объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Объявление создано"),
            @ApiResponse(responseCode = "401", description = "Не авторизован")
    })
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<AdDTO> addAd(
            @RequestPart("properties") @Valid CreateOrUpdateAdDTO properties,
            @RequestPart("image") MultipartFile image) {
        // TODO: реализовать на Этапе III
        // Возвращаем DTO с ID (pk) созданной сущности
        AdDTO response = AdDTO.builder()
                .pk(1)  // заглушка, потом будет реальный ID
                .author(1)
                .image(String.format(AD_IMAGE_PATH, 1))
                .price(properties.getPrice())
                .title(properties.getTitle())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Получение информации об объявлении")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ExtendedAdDTO> getAds(
            @Parameter(description = "ID объявления") @PathVariable Integer id) {
        // TODO: реализовать на Этапе III
        return ResponseEntity.ok(new ExtendedAdDTO());
    }

    @Operation(summary = "Удаление объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Объявление удалено"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeAd(
            @Parameter(description = "ID объявления") @PathVariable Integer id) {
        // TODO: реализовать на Этапе III
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Обновление информации об объявлении")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<AdDTO> updateAds(
            @Parameter(description = "ID объявления") @PathVariable Integer id,
            @Valid @RequestBody CreateOrUpdateAdDTO properties) {
        // TODO: реализовать на Этапе III
        // Возвращаем обновлённый DTO
        AdDTO response = AdDTO.builder()
                .pk(id)
                .author(1)
                .image(String.format(AD_IMAGE_PATH, id))
                .price(properties.getPrice())
                .title(properties.getTitle())
                .build();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получение объявлений авторизованного пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "401", description = "Не авторизован")
    })
    @GetMapping("/me")
    public ResponseEntity<AdsDTO> getAdsMe() {
        // TODO: реализовать на Этапе III
        return ResponseEntity.ok(new AdsDTO(0, Collections.emptyList()));
    }

    @Operation(summary = "Обновление картинки объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено")
    })
    @PatchMapping(value = "/{id}/image", consumes = "multipart/form-data", produces = "application/octet-stream")
    public ResponseEntity<byte[]> updateImage(
            @Parameter(description = "ID объявления") @PathVariable Integer id,
            @RequestPart("image") MultipartFile image) {
        // TODO: реализовать на Этапе IV
        return ResponseEntity.ok(new byte[0]);
    }
}