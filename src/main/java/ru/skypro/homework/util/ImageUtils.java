package ru.skypro.homework.util;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.constant.ErrorMessages;

public final class ImageUtils {

    private ImageUtils() {
    }

    public static String encodeImage(MultipartFile image) {
        try {
            byte[] bytes = image.getBytes();
            return ErrorMessages.BASE64_IMAGE_PREFIX + java.util.Base64.getEncoder().encodeToString(bytes);
        } catch (Exception e) {
            throw new RuntimeException(ErrorMessages.FAILED_TO_READ_IMAGE, e);
        }
    }
}
