package ru.skypro.homework.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.skypro.homework.exception.AdNotFoundException;
import ru.skypro.homework.exception.CommentNotFoundException;
import ru.skypro.homework.exception.CurrentPasswordIncorrectException;
import ru.skypro.homework.exception.UserNotFoundException;

/**
 * Глобальный обработчик исключений.
 * Перехватывает кастомные исключения и возвращает корректные HTTP-статусы.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Обработка неверных учётных данных.
     * Возвращает 401 Unauthorized.
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Void> handleBadCredentials(BadCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    /**
     * Обработка нарушения прав доступа.
     * Возвращает 403 Forbidden.
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> handleAccessDenied(AccessDeniedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    /**
     * Обработка исключения: пользователь не найден.
     * Возвращает 404 Not Found.
     */
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Void> handleUserNotFound(UserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Обработка исключения: объявление не найдено.
     * Возвращает 404 Not Found.
     */
    @ExceptionHandler(AdNotFoundException.class)
    public ResponseEntity<Void> handleAdNotFound(AdNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Обработка исключения: комментарий не найден.
     * Возвращает 404 Not Found.
     */
    @ExceptionHandler(CommentNotFoundException.class)
    public ResponseEntity<Void> handleCommentNotFound(CommentNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Обработка исключения: неверный текущий пароль.
     * Возвращает 400 Bad Request.
     */
    @ExceptionHandler(CurrentPasswordIncorrectException.class)
    public ResponseEntity<Void> handleCurrentPasswordIncorrect(CurrentPasswordIncorrectException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    /**
     * Обработка ошибок валидации DTO.
     * Возвращает 400 Bad Request.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Void> handleValidation(MethodArgumentNotValidException ex) {
        ex.getBindingResult().getFieldErrors().forEach(e -> log.error("Validation error: {} - {}", e.getField(), e.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
}
