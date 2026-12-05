package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;

public interface UserService {

    void setPassword(String username, String currentPassword, String newPassword);

    User getUser(String username);

    UpdateUser updateUser(String username, UpdateUser updateUser);

    void updateUserImage(String username, MultipartFile image);
}
