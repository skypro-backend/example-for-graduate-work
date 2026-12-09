package ru.skypro.homework.util;

public final class ImageUtils {

    private ImageUtils() {
    }

    public static String imageUrl(String filename) {
        return "/api/images/" + filename;
    }
}
