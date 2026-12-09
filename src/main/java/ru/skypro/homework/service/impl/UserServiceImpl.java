package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.UserService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final ImageService imageService;

    @Override
    @Transactional
    public void setPassword(String username, String currentPassword, String newPassword) {
        UserModel user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.USER_NOT_FOUND));
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new RuntimeException(ErrorMessages.CURRENT_PASSWORD_INCORRECT);
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUser(String username) {
        return userRepository.findByUsername(username)
                .map(userMapper::toUserDTO);
    }

    @Override
    @Transactional
    public Optional<UpdateUser> updateUser(String username, UpdateUser updateUser) {
        return userRepository.findByUsername(username)
                .map(user -> {
                    userMapper.updateUserFromDTO(user, updateUser);
                    userRepository.save(user);
                    return updateUser;
                });
    }

    @Override
    @Transactional
    public void updateUserImage(String username, MultipartFile image) {
        UserModel user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.USER_NOT_FOUND));
        if (user.getImage() != null) {
            imageService.deleteImage(user.getImage());
        }
        String filename = imageService.saveImage(image);
        user.setImage(filename);
        userRepository.save(user);
    }
}
