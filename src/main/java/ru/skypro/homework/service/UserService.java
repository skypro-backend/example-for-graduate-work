package ru.skypro.homework.service;

import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.dto.NewPassword;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface UserService {
    User getUser(String email);
    UpdateUser updateUser(String email, UpdateUser updateUser);
    void updatePassword(String email, NewPassword newPassword);
    void updateUserImage(String email, MultipartFile image) throws IOException;
    byte[] getUserImage(String email) throws IOException;
}