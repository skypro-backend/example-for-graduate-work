package ru.skypro.homework.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

/**
 * Сервис для работы с файлами (картинками).
 */
public interface FileService {

    /**
     * Загрузить файл в указанную подпапку.
     *
     * @param file      файл для загрузки
     * @param subfolder подпапка (например, "ads" или "users")
     * @return URL загруженного файла
     */
    String uploadImage(MultipartFile file, String subfolder);

    /**
     * Получить файл по его URL.
     *
     * @param path путь к файлу (например, "/images/ads/uuid.jpg")
     * @return ресурс файла
     */
    Resource downloadImage(String path);
}