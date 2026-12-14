package ru.skypro.homework;

public final class Constants {
    private Constants() {
        // приватный конструктор — класс не должен инстанцироваться
    }

    // Пути к изображениям
    public static final String AD_IMAGE_PATH = "/ads/%d/image";
    public static final String USER_IMAGE_PATH = "/users/%d/image";
    public static final String DEFAULT_IMAGE = "/images/default.png";

    // Ограничения из OpenAPI
    public static final int TITLE_MIN_LENGTH = 4;
    public static final int TITLE_MAX_LENGTH = 32;
    public static final int DESCRIPTION_MIN_LENGTH = 8;
    public static final int DESCRIPTION_MAX_LENGTH = 64;
    public static final int COMMENT_MIN_LENGTH = 8;
    public static final int COMMENT_MAX_LENGTH = 64;
    public static final int PASSWORD_MIN_LENGTH = 8;
    public static final int PASSWORD_MAX_LENGTH = 16;
    public static final int USERNAME_MIN_LENGTH = 4;
    public static final int USERNAME_MAX_LENGTH = 32;
    public static final int FIRST_NAME_MIN_LENGTH = 2;
    public static final int FIRST_NAME_MAX_LENGTH = 16;
    public static final int LAST_NAME_MIN_LENGTH = 2;
    public static final int LAST_NAME_MAX_LENGTH = 16;
    public static final int UPDATE_FIRST_NAME_MIN_LENGTH = 3;
    public static final int UPDATE_FIRST_NAME_MAX_LENGTH = 10;
    public static final int UPDATE_LAST_NAME_MIN_LENGTH = 3;
    public static final int UPDATE_LAST_NAME_MAX_LENGTH = 10;
    public static final int PRICE_MIN = 0;
    public static final int PRICE_MAX = 10000000;

    // Regex для телефона
    public static final String PHONE_PATTERN = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}";
}