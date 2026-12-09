package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.model.ImageModel;
import ru.skypro.homework.repository.ImageRepository;
import ru.skypro.homework.service.ImageService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final ImageRepository imageRepository;

    @Value("${image.upload-dir}")
    private String uploadDir;

    @Override
    @Transactional
    public String saveImage(MultipartFile file) {
        try {
            String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Path filePath = uploadPath.resolve(filename);
            Files.write(filePath, file.getBytes());

            ImageModel imageModel = new ImageModel();
            imageModel.setFilename(filename);
            imageModel.setContentType(file.getContentType());
            imageModel.setSize(file.getSize());
            imageModel.setBytes(file.getBytes());
            imageRepository.save(imageModel);

            return filename;
        } catch (IOException e) {
            log.error(ErrorMessages.FAILED_TO_SAVE_IMAGE, e);
            throw new RuntimeException(ErrorMessages.FAILED_TO_SAVE_IMAGE, e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<byte[]> getImageBytes(String filename) {
        return imageRepository.findByFilename(filename)
                .map(ImageModel::getBytes);
    }

    @Override
    @Transactional
    public void deleteImage(String filename) {
        imageRepository.findByFilename(filename).ifPresent(image -> {
            imageRepository.delete(image);
            try {
                Path filePath = Paths.get(uploadDir, filename);
                Files.deleteIfExists(filePath);
            } catch (IOException e) {
                log.warn("Failed to delete image file: {}", filename, e);
            }
        });
    }
}
