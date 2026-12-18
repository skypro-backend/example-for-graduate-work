package ru.skypro.homework.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Исключение: ошибка при работе с изображением.
 */
@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class ImageStorageException extends RuntimeException {

    public ImageStorageException(String message) {
        super(message);
    }
}
