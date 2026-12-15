package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUserDTO;
import ru.skypro.homework.dto.UserDTO;

public interface UserService {
    UserDTO getCurrentUser(String username);
    void updateCurrentUser(String username, UpdateUserDTO updateUser);

    // Этап IV
    byte[] getImage(Integer userId);
    void updateImage(String username, MultipartFile image);
}