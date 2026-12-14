package ru.skypro.homework.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    String uploadImage(MultipartFile file, String subfolder);
    Resource downloadImage(String path);
}