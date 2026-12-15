package ru.skypro.homework.service.impl;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.service.FileService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Реализация сервиса для работы с файлами.
 * Сохраняет файлы в папку uploads в корне проекта и отдаёт их по URL.
 */
@Service
public class FileServiceImpl implements FileService {

    private final Path rootLocation = Paths.get(System.getProperty("user.dir"), "uploads");

    /**
     * Конструктор создаёт папку uploads, если её нет.
     */
    public FileServiceImpl() {
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось создать директорию для загрузки файлов", e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String uploadImage(MultipartFile file, String subfolder) {
        try {
            Path folder = rootLocation.resolve(subfolder);
            Files.createDirectories(folder);

            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String filename = UUID.randomUUID() + extension;

            Path destination = folder.resolve(filename);
            file.transferTo(destination.toFile());

            return "/images/" + subfolder + "/" + filename;
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при сохранении файла", e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Resource downloadImage(String path) {
        String cleanPath = path.replace("/images/", "");
        Path filePath = rootLocation.resolve(cleanPath);
        return new FileSystemResource(filePath);
    }
}