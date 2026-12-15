package ru.skypro.homework.dto;

import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Login {

    @Size(min = 8, max = 16)
    private String password;

    @Size(min = 4, max = 32)
    private String username;

}
