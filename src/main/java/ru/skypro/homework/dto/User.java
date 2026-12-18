package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * DTO с информацией о пользователе.
 */
@Data
@Schema(description = "Информация о пользователе")
public class User {

    /** ID пользователя */
    @Schema(description = "id пользователя")
    private Integer id;

    /** Логин (email) пользователя */
    @Schema(description = "логин пользователя")
    private String email;

    /** Имя пользователя */
    @Schema(description = "имя пользователя")
    private String firstName;

    /** Фамилия пользователя */
    @Schema(description = "фамилия пользователя")
    private String lastName;

    /** Телефон пользователя */
    @Schema(description = "телефон пользователя")
    private String phone;

    /** Роль пользователя */
    @Schema(description = "роль пользователя", example = "USER")
    private Role role;

    /** Ссылка на аватар пользователя */
    @Schema(description = "ссылка на аватар пользователя")
    private String image;
}
