package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

//import java.nio.file.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Slf4j
@Service
//@RequiredArgsConstructor
public class ImageService {


    @Value("${app.upload.dir}")
    private String uploadDir;

    @Transactional
    public String updateImage(MultipartFile image, String oldImagePath) {
        //можно будет потом контроль пропорций (Java ImageIO). Но сначала разобраться с выгрузкой и прочим

        if (image == null || image.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Файл изображения не может быть пустым");
        }

        long maxSizeBytes = 10 * 1024 * 1024;
        if (image.getSize() > maxSizeBytes) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Размер файла превышает 10 Мб. ( " + (image.getSize() / 1024 / 1024) + " Мб )");
        }
        //стандарт безопасности (Defense in Depth)
        // Проверка MIME-типа (ContentType)
        String contentType = image.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Разрешены только файлы изображений");
        }

        // Проверка расширения файла
        String originalFilename = image.getOriginalFilename();
        if (originalFilename == null || !originalFilename.toLowerCase().matches(".*\\.(jpg|jpeg|png|gif|webp)$")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Неподдерживаемый формат файла. Разрешены: jpg, jpeg, png, gif, webp");
        }

        String extension = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
        String uniqueFilename = UUID.randomUUID().toString() + extension;

        try {

            java.nio.file.Path path = java.nio.file.Paths.get(uploadDir, uniqueFilename);

            java.nio.file.Files.createDirectories(path.getParent()); // по необходимости создает все необходимые директории в пути

            if (oldImagePath != null && !oldImagePath.isBlank()) {
                try {
                    String filename = oldImagePath.substring(oldImagePath.lastIndexOf("/") + 1);

                    Path filePath = Paths.get(uploadDir, filename).toAbsolutePath();

                    if (Files.deleteIfExists(filePath)) {
                        log.info("Старое изображение успешно удалено: {}", filename);
                    }
                } catch (Exception e) {
                    log.error("Не удалось удалить старое изображение: {}", oldImagePath, e);
                }
            }

            image.transferTo(path.toFile()); // Переносит файл из временного хранилища Spring в папку
            log.info("Изображение сохранено");

        } catch (Exception e) {
            log.error("Ошибка при сохранении изображения");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Не удалось сохранить изображение");
        }
        return "/images/" + uniqueFilename;
    }

}
