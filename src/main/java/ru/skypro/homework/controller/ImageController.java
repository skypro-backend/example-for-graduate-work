package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.service.ImageService;

import java.util.Optional;

/**
 * Контроллер для получения изображений.
 * Обеспечивает публичный доступ к загруженным изображениям по URL.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/images")
public class ImageController {

    /** Сервис управления изображениями */
    private final ImageService imageService;

    /**
     * Получение изображения по имени файла.
     * Публичный эндпоинт для загрузки изображений фронтендом.
     * @param filename имя файла изображения
     * @return байты изображения или 404
     */
    @Operation(summary = "Получение изображения по имени файла")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Изображение найдено"),
            @ApiResponse(responseCode = "404", description = "Изображение не найдено", content = @Content)
    })
    @GetMapping(
            value = {"{filename}", "{filename}/*"},
            produces = {
                    MediaType.IMAGE_PNG_VALUE,
                    MediaType.IMAGE_JPEG_VALUE,
                    MediaType.IMAGE_GIF_VALUE,
                    "image/*"
            }
    )
    public ResponseEntity<byte[]> getImage(
            @Parameter(description = "имя файла изображения")
            @PathVariable String filename) {
        Optional<byte[]> imageBytes = imageService.getImageBytes(filename);
        if (imageBytes.isPresent()) {
            return ResponseEntity.ok(imageBytes.get());
        }
        return ResponseEntity.notFound().build();
    }
}
