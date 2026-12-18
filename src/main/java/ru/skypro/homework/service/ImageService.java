package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

/**
 * Сервис управления изображениями.
 * Обеспечивает сохранение, получение и удаление изображений из файловой системы.
 */
public interface ImageService {

    /**
     * Сохранение изображения в файловую систему.
     * @param file файл изображения
     * @return уникальное имя сохранённого файла
     */
    String saveImage(MultipartFile file);

    /**
     * Получение байтов изображения по имени файла.
     * @param filename имя файла
     * @return Optional с байтами изображения
     */
    Optional<byte[]> getImageBytes(String filename);

    /**
     * Удаление изображения из файловой системы и базы данных.
     * @param filename имя файла
     */
    void deleteImage(String filename);
}
