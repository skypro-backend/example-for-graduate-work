package ru.skypro.homework.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Базовый кастомный исключение приложения.
 * Расширяет RuntimeException для обработки в GlobalExceptionHandler.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class AdNotFoundException extends RuntimeException {

    public AdNotFoundException(String message) {
        super(message);
    }
}
