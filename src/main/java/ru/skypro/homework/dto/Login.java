package ru.skypro.homework.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
public class Login {

    @NotBlank
    private String username;

    @NotBlank
    private String password;
}