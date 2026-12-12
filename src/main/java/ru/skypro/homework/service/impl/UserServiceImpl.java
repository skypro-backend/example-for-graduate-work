package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final SecurityUtils securityUtils;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User getUser() {
        UserEntity currentUser = securityUtils.getCurrentUser();
        return userMapper.toDto(currentUser);
    }

    @Override
    public UpdateUser updateUser(UpdateUser updateUser) {
        UserEntity currentUser = securityUtils.getCurrentUser();
        userMapper.updateEntityFromDto(updateUser, currentUser);
        UserEntity saved = userRepository.save(currentUser);
        return userMapper.toUpdateUserDto(saved);
    }

    @Override
    public void setPassword(String currentPassword, String newPassword) {
        UserEntity currentUser = securityUtils.getCurrentUser();

        if (!passwordEncoder.matches(currentPassword, currentUser.getPassword())) {
            throw new IllegalArgumentException("Неверный текущий пароль");
        }

        currentUser.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(currentUser);
    }
}