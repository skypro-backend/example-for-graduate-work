package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;

import java.util.Optional;

public interface UserService {

    void setPassword(String username, String currentPassword, String newPassword);

    Optional<User> getUser(String username);

    Optional<UpdateUser> updateUser(String username, UpdateUser updateUser);

    void updateUserImage(String username, MultipartFile image);
}
