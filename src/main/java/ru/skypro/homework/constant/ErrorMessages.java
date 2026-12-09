package ru.skypro.homework.constant;

public final class ErrorMessages {

    private ErrorMessages() {
    }

    public static final String USER_NOT_FOUND = "User not found";
    public static final String AD_NOT_FOUND = "Ad not found";
    public static final String COMMENT_NOT_FOUND = "Comment not found";
    public static final String ACCESS_DENIED = "Access denied";
    public static final String CURRENT_PASSWORD_INCORRECT = "Current password is incorrect";
    public static final String COMMENT_NOT_BELONG_TO_AD = "Comment does not belong to this ad";
    public static final String FAILED_TO_SAVE_IMAGE = "Failed to save image";
    public static final String FAILED_TO_READ_IMAGE = "Failed to read image";
    public static final String USER_NOT_FOUND_WITH_USERNAME = "User not found: ";
    public static final String BASE64_IMAGE_PREFIX = "data:image/jpeg;base64,";
}
