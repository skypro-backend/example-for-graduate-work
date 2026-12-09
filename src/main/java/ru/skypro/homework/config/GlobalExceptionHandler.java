package ru.skypro.homework.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.skypro.homework.constant.ErrorMessages;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Void> handleBadCredentials(BadCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Void> handleAccessDenied(AccessDeniedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Void> handleRuntimeException(RuntimeException ex) {
        if (ex.getMessage().equals(ErrorMessages.CURRENT_PASSWORD_INCORRECT)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        if (ex.getMessage().equals(ErrorMessages.USER_NOT_FOUND)
                || ex.getMessage().equals(ErrorMessages.AD_NOT_FOUND)
                || ex.getMessage().equals(ErrorMessages.COMMENT_NOT_FOUND)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        if (ex.getMessage().equals(ErrorMessages.ACCESS_DENIED)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}
