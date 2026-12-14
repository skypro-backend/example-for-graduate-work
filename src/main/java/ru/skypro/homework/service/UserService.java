package ru.skypro.homework.service;

import ru.skypro.homework.dto.UpdateUserDTO;
import ru.skypro.homework.dto.UserDTO;

public interface UserService {
    UserDTO getCurrentUser(String username);
    void updateCurrentUser(String username, UpdateUserDTO updateUser);
}