package ru.skypro.homework.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
/**
 * Сервис для работы с файлами на диске.
 * Отвечает за сохранение загруженных картинок и чтение их для отдачи клиенту.
 */
public class FileService {

    @Value("${app.images.path}")
    private String uploadDir;

    public String saveImage(MultipartFile image) throws IOException {

        if (image == null || image.isEmpty()) {
            return null;
        }

        String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, fileName);

        Files.createDirectories(filePath.getParent());
        Files.copy(image.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return fileName;
    }

    public byte[] getImage(String fileName) throws IOException {
        if (fileName == null || fileName.isEmpty()) {
            return new byte[0];
        }
        Path filePath = Paths.get(uploadDir, fileName);
        if (Files.exists(filePath)) {
            return Files.readAllBytes(filePath);
        }
        return new byte[0];
    }
}