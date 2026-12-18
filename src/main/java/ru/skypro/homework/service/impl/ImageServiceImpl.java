package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.exception.ImageStorageException;
import ru.skypro.homework.model.ImageModel;
import ru.skypro.homework.repository.ImageRepository;
import ru.skypro.homework.service.ImageService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.UUID;

/**
 * Реализация сервиса управления изображениями.
 * Сохраняет изображения в файловую систему и резервно в БД.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    /** JPA-репозиторий для резервного хранения изображений в БД */
    private final ImageRepository imageRepository;

    /** Путь к директории загрузки изображений (из application.properties) */
    @Value("${image.upload-dir}")
    private String uploadDir;

    /**
     * Сохранение изображения в файловую систему с резервным копированием в БД.
     * Генерирует уникальное имя файла и сохраняет в директорию uploadDir.
     */
    @Override
    @Transactional
    public String saveImage(MultipartFile file) {
        try {
            // Генерируем уникальное имя: UUID + оригинальное имя
            String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);
            // Создаём директорию если не существует
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Path filePath = uploadPath.resolve(filename);
            // Сохраняем файл в ФС
            Files.write(filePath, file.getBytes());

            // Резервное копирование в БД
            ImageModel imageModel = new ImageModel();
            imageModel.setFilename(filename);
            imageModel.setContentType(file.getContentType());
            imageModel.setSize(file.getSize());
            imageModel.setBytes(file.getBytes());
            imageRepository.save(imageModel);

            return filename;
        } catch (IOException e) {
            log.error(ErrorMessages.FAILED_TO_SAVE_IMAGE, e);
            throw new ImageStorageException(ErrorMessages.FAILED_TO_SAVE_IMAGE);
        }
    }

    /**
     * Получение байтов изображения из БД.
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<byte[]> getImageBytes(String filename) {
        return imageRepository.findByFilename(filename)
                .map(ImageModel::getBytes);
    }

    /**
     * Удаление изображения из файловой системы и БД.
     */
    @Override
    @Transactional
    public void deleteImage(String filename) {
        imageRepository.findByFilename(filename).ifPresent(image -> {
            // Удаляем запись из БД
            imageRepository.delete(image);
            try {
                // Удаляем файл из ФС
                Path filePath = Paths.get(uploadDir, filename);
                Files.deleteIfExists(filePath);
            } catch (IOException e) {
                log.warn("Failed to delete image file: {}", filename, e);
            }
        });
    }
}
