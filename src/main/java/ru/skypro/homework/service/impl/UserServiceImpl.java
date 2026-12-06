package ru.skypro.homework.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.service.UserService;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private static final User EMPTY_USER = createEmptyUser();

    private static User createEmptyUser() {
        User user = new User();
        user.setId(0);
        user.setEmail("");
        user.setFirstName("");
        user.setLastName("");
        user.setPhone("");
        user.setImage("");
        return user;
    }

    @Override
    public void setPassword(String username, String currentPassword, String newPassword) {
        // TODO: implement
    }

    @Override
    public Optional<User> getUser(String username) {
        return Optional.of(EMPTY_USER);
    }

    @Override
    public Optional<UpdateUser> updateUser(String username, UpdateUser updateUser) {
        return Optional.ofNullable(updateUser);
    }

    @Override
    public void updateUserImage(String username, MultipartFile image) {
        // TODO: implement
    }
}
