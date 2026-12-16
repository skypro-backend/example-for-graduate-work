package ru.skypro.homework.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Информация о пользователе")
/** DTO представления пользователя. */
public class UserDTO {

    @Schema(description = "ID пользователя", example = "1")
    private Integer id;

    @Schema(description = "Логин пользователя", example = "ivan@example.com")
    private String email;

    @Schema(description = "Имя пользователя", example = "Иван")
    private String firstName;

    @Schema(description = "Фамилия пользователя", example = "Иванов")
    private String lastName;

    @Schema(description = "Телефон пользователя", example = "+7(900)123-45-67")
    private String phone;

    @Schema(description = "Роль пользователя", example = "USER")
    private Role role;

    @Schema(description = "Ссылка на аватар пользователя", example = "/users/1/image")
    private String image;
}