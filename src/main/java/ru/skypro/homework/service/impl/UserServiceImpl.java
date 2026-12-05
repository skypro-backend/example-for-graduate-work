package ru.skypro.homework.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.service.UserService;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public void setPassword(String username, String currentPassword, String newPassword) {
        // TODO: implement
    }

    @Override
    public User getUser(String username) {
        User user = new User();
        user.setId(0);
        user.setEmail(username);
        user.setFirstName("");
        user.setLastName("");
        user.setPhone("");
        user.setImage("");
        return user;
    }

    @Override
    public UpdateUser updateUser(String username, UpdateUser updateUser) {
        return updateUser;
    }

    @Override
    public void updateUserImage(String username, MultipartFile image) {
        // TODO: implement
    }
}
