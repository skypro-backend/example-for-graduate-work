package ru.skypro.homework.util;

/**
 * Утилитарный класс для работы с изображениями.
 * Предоставляет методы для генерации URL-путей к изображениям.
 */
public final class ImageUtils {

    /** Приватный конструктор для предотвращения инстанцирования */
    private ImageUtils() {
    }

    /**
     * Генерация URL-пути к изображению по имени файла.
     * @param filename имя файла изображения
     * @return URL-путь вида /api/images/{filename}
     */
    public static String imageUrl(String filename) {
        return "/api/images/" + filename;
    }
}
