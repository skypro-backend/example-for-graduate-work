package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.Ads;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.service.AdService;

import javax.validation.Valid;
import java.security.Principal;
import java.util.Optional;

/**
 * Контроллер управления объявлениями.
 * Предоставляет CRUD-операции для объявлений с проверкой прав доступа.
 */
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
@RequestMapping("/ads")
public class AdController {

    /** Сервис управления объявлениями */
    private final AdService adService;

    /**
     * Получение всех объявлений с пагинацией (публичный доступ).
     * @param pageable параметры пагинации
     * @return список всех объявлений
     */
    @Operation(summary = "Получение всех объявлений")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список объявлений",
                    content = @Content(schema = @Schema(implementation = Ads.class)))
    })
    @GetMapping
    public ResponseEntity<Ads> getAllAds(Pageable pageable) {
        return ResponseEntity.ok(adService.getAllAds(pageable));
    }

    /**
     * Создание нового объявления с изображением.
     * @param image файл изображения объявления
     * @param properties свойства создаваемого объявления
     * @param principal текущий авторизованный пользователь
     * @return ID созданного объявления
     */
    @Operation(summary = "Добавление объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Объявление создано",
                    content = @Content(schema = @Schema(implementation = Ad.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content)
    })
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Integer> addAd(@Parameter(description = "файл изображения") @RequestParam("image") MultipartFile image,
                                          @Parameter(description = "свойства объявления") @RequestPart("properties") @Valid CreateOrUpdateAd properties,
                                          @Parameter(hidden = true) Principal principal) {
        Ad ad = adService.addAd(properties, image, principal.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(ad.getPk());
    }

    /**
     * Получение объявлений текущего пользователя.
     * @param principal текущий авторизованный пользователь
     * @return список объявлений пользователя
     */
    @Operation(summary = "Получение объявлений авторизованного пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список объявлений",
                    content = @Content(schema = @Schema(implementation = Ads.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content)
    })
    @GetMapping("/me")
    public ResponseEntity<Ads> getAdsMe(@Parameter(hidden = true) Principal principal) {
        return ResponseEntity.ok(adService.getAdsMe(principal.getName()));
    }

    /**
     * Получение детальной информации об объявлении по ID.
     * @param id ID объявления
     * @return детальная информация об объявлении или 404
     */
    @Operation(summary = "Получение информации об объявлении")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Информация об объявлении",
                    content = @Content(schema = @Schema(implementation = ExtendedAd.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<ExtendedAd> getAds(@Parameter(description = "id объявления") @PathVariable Integer id) {
        Optional<ExtendedAd> result = adService.getAdById(id);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Обновление информации об объявлении.
     * Доступно только автору объявления или пользователю с ролью ADMIN.
     * @param id ID объявления
     * @param properties обновляемые данные
     * @param principal текущий авторизованный пользователь
     * @return обновлённое объявление или 404
     */
    @Operation(summary = "Обновление информации об объявлении")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Объявление обновлено",
                    content = @Content(schema = @Schema(implementation = Ad.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён", content = @Content),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено", content = @Content)
    })
    @PatchMapping("/{id}")
    public ResponseEntity<Ad> updateAds(@Parameter(description = "id объявления") @PathVariable Integer id,
                                         @RequestBody @Valid CreateOrUpdateAd properties,
                                         @Parameter(hidden = true) Principal principal) {
        Optional<Ad> result = adService.updateAd(id, properties, principal.getName());
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Удаление объявления.
     * Доступно только автору объявления или пользователю с ролью ADMIN.
     * @param id ID объявления
     * @param principal текущий авторизованный пользователь
     */
    @Operation(summary = "Удаление объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Объявление удалено"),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён", content = @Content),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeAd(@Parameter(description = "id объявления") @PathVariable Integer id, @Parameter(hidden = true) Principal principal) {
        adService.removeAd(id, principal.getName());
        return ResponseEntity.noContent().build();
    }

    /**
     * Обновление изображения объявления.
     * Доступно только автору объявления или пользователю с ролью ADMIN.
     * @param id ID объявления
     * @param image новое изображение
     * @param principal текущий авторизованный пользователь
     */
    @Operation(summary = "Обновление картинки объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Картинка обновлена"),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён", content = @Content),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено", content = @Content)
    })
    @PatchMapping("/{id}/image")
    public ResponseEntity<Void> updateImage(@Parameter(description = "id объявления") @PathVariable Integer id,
                                             @Parameter(description = "файл изображения") @RequestParam("image") MultipartFile image,
                                             @Parameter(hidden = true) Principal principal) {
        adService.updateImage(id, image, principal.getName());
        return ResponseEntity.ok().build();
    }
}
