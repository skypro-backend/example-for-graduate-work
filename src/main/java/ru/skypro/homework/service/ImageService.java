package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

public interface ImageService {

    String saveImage(MultipartFile file);

    Optional<byte[]> getImageBytes(String filename);

    void deleteImage(String filename);
}
