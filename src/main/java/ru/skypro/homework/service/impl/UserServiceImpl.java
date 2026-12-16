package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUserDTO;
import ru.skypro.homework.dto.UserDTO;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.UserService;

import java.io.IOException;

@Service
@RequiredArgsConstructor
/** Реализация сервиса профиля пользователя. */
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    /**
     * Возвращает профиль авторизованного пользователя.
     *
     * @param username логин пользователя
     * @return DTO профиля
     */
    public UserDTO getCurrentUser(String username) {
        return userRepository.findByUsername(username)
                .map(userMapper::toDTO)
                .orElseThrow(() -> new IllegalStateException("User not found"));
    }

    @Override
    /**
     * Обновляет имя, фамилию и телефон пользователя.
     *
     * @param username   логин пользователя
     * @param updateUser новые данные профиля
     */
    public void updateCurrentUser(String username, UpdateUserDTO updateUser) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"));
        user.setFirstName(updateUser.getFirstName());
        user.setLastName(updateUser.getLastName());
        user.setPhone(updateUser.getPhone());
        userRepository.save(user);
    }

    // === Этап IV ===
    @Override
    /**
     * Возвращает байты аватара пользователя.
     *
     * @param userId идентификатор пользователя
     * @return байты аватара или {@code null}, если не задан
     * @throws ru.skypro.homework.exception.NotFoundException если пользователь не найден
     */
    public byte[] getImage(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found: " + userId));
        return user.getAvatar();
    }

    @Override
    /**
     * Обновляет аватар авторизованного пользователя.
     *
     * @param username логин пользователя
     * @param image    загружаемый файл-аватар
     */
    public void updateImage(String username, MultipartFile image) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("User not found"));
        user.setAvatar(toBytes(image));
        userRepository.save(user);
    }

    private byte[] toBytes(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Image is empty");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Only image files are allowed");
        }
        try {
            return file.getBytes();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read image", e);
        }
    }
}