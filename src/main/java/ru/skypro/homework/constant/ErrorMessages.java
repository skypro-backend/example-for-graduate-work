package ru.skypro.homework.constant;

public final class ErrorMessages {

    /** Приватный конструктор для предотвращения инстанцирования */
    private ErrorMessages() {
    }

    /** Сообщение об ошибке: пользователь не найден */
    public static final String USER_NOT_FOUND = "User not found";
    /** Сообщение об ошибке: объявление не найдено */
    public static final String AD_NOT_FOUND = "Ad not found";
    /** Сообщение об ошибке: комментарий не найден */
    public static final String COMMENT_NOT_FOUND = "Comment not found";
    /** Сообщение об ошибке: доступ запрещён */
    public static final String ACCESS_DENIED = "Access denied";
    /** Сообщение об ошибке: текущий пароль неверный */
    public static final String CURRENT_PASSWORD_INCORRECT = "Current password is incorrect";
    /** Сообщение об ошибке: комментарий не принадлежит объявлению */
    public static final String COMMENT_NOT_BELONG_TO_AD = "Comment does not belong to this ad";
    /** Сообщение об ошибке: не удалось сохранить изображение */
    public static final String FAILED_TO_SAVE_IMAGE = "Failed to save image";
    /** Сообщение об ошибке: не удалось прочитать изображение */
    public static final String FAILED_TO_READ_IMAGE = "Failed to read image";
    /** Префикс сообщения: пользователь не найден с именем */
    public static final String USER_NOT_FOUND_WITH_USERNAME = "User not found: ";
}
