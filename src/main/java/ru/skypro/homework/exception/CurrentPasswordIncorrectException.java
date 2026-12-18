package ru.skypro.homework.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Исключение: текущий пароль неверный.
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CurrentPasswordIncorrectException extends RuntimeException {

    public CurrentPasswordIncorrectException(String message) {
        super(message);
    }
}
