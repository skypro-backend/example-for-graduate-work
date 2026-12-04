package ru.skypro.homework.service.impl;

import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public User getUser() {
        return new User();
    }

    @Override
    public UpdateUser updateUser(UpdateUser updateUser) {
        return updateUser;
    }

    @Override
    public void setPassword(String currentPassword, String newPassword) {

    }
}