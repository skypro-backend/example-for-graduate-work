package ru.skypro.homework.exception;
/** Исключение «ресурс не найден», транслируется в HTTP 404. */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}