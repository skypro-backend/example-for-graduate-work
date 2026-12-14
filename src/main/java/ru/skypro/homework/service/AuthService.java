package ru.skypro.homework.service;

import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.NewPasswordDTO;
import ru.skypro.homework.dto.Register;

public interface AuthService {
    void register(Register register);
    boolean login(Login login);
    void changePassword(String username, String currentPassword, String newPassword);
}