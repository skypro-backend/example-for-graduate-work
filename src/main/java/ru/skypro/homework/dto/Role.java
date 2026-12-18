package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Перечисление ролей пользователей.
 */
@Schema(description = "роль пользователя", example = "USER")
public enum Role {
    USER,
    ADMIN
}
