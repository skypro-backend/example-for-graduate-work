package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.exception.CurrentPasswordIncorrectException;
import ru.skypro.homework.exception.UserNotFoundException;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.UserService;

import java.util.Optional;

/**
 * Реализация сервиса управления пользователями.
 * Обрабатывает операции с профилем: смена пароля, обновление данных, загрузка аватара.
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    /** JPA-репозиторий пользователей */
    private final UserRepository userRepository;
    /** Маппер для преобразования между DTO и Entity */
    private final UserMapper userMapper;
    /** Кодировщик паролей BCrypt */
    private final PasswordEncoder passwordEncoder;
    /** Сервис управления изображениями */
    private final ImageService imageService;

    /**
     * Обновление пароля с проверкой текущего.
     * Сравнивает currentPassword с хешем в БД, при совпадении шифрует и сохраняет новый пароль.
     */
    @Override
    @Transactional
    public void setPassword(String username, String currentPassword, String newPassword) {
        UserModel user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));
        // Проверяем текущий пароль через BCrypt
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new CurrentPasswordIncorrectException(ErrorMessages.CURRENT_PASSWORD_INCORRECT);
        }
        // Шифруем и сохраняем новый пароль
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    /**
     * Получение информации о пользователе.
     * @param username имя пользователя
     * @return Optional с DTO пользователя
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUser(String username) {
        return userRepository.findByUsername(username)
                .map(userMapper::toUserDTO);
    }

    /**
     * Обновление информации о пользователе.
     * @param username имя пользователя
     * @param updateUser данные для обновления
     * @return Optional с обновлённым профилем
     */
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

    /**
     * Обновление аватара пользователя.
     * Удаляет старое изображение и сохраняет новое.
     */
    @Override
    @Transactional
    public void updateUserImage(String username, MultipartFile image) {
        UserModel user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));
        // Удаляем старое изображение из ФС и БД
        if (user.getImage() != null) {
            imageService.deleteImage(user.getImage());
        }
        // Сохраняем новое изображение
        String filename = imageService.saveImage(image);
        user.setImage(filename);
        userRepository.save(user);
    }
}
