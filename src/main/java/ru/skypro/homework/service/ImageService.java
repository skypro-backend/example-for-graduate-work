package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.model.ImageEntity;
import ru.skypro.homework.repository.ImageRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageRepository imageRepository;

    @Value("${image.upload.dir:uploads}")
    private String uploadDir;

    public ImageEntity saveImage(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path dir = Paths.get(uploadDir).toAbsolutePath().normalize();
        if (!Files.exists(dir)) {
            Files.createDirectories(dir);
        }
        Path filePath = dir.resolve(fileName);
        file.transferTo(filePath.toFile());

        ImageEntity entity = new ImageEntity();
        entity.setFileName(fileName);
        entity.setFilePath(filePath.toString());
        return imageRepository.save(entity);
    }

    public byte[] getImage(Long id) throws IOException {
        ImageEntity entity = imageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        return Files.readAllBytes(Paths.get(entity.getFilePath()));
    }

    public String getImageUrl(Long id) {
        return "/images/" + id;
    }
}