package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;

import java.util.Optional;

/**
 * Сервис управления пользователями.
 * Предоставляет операции с профилем пользователя: получение, обновление, смена пароля, загрузка аватара.
 */
public interface UserService {

    /**
     * Обновление пароля пользователя с проверкой текущего пароля.
     * @param username имя пользователя
     * @param currentPassword текущий пароль для проверки
     * @param newPassword новый пароль
     */
    void setPassword(String username, String currentPassword, String newPassword);

    /**
     * Получение информации о пользователе по имени.
     * @param username имя пользователя
     * @return Optional с информацией о пользователе
     */
    Optional<User> getUser(String username);

    /**
     * Обновление информации о пользователе.
     * @param username имя пользователя
     * @param updateUser данные для обновления
     * @return Optional с обновлённым профилем
     */
    Optional<UpdateUser> updateUser(String username, UpdateUser updateUser);

    /**
     * Обновление аватара пользователя.
     * @param username имя пользователя
     * @param image файл аватара
     */
    void updateUserImage(String username, MultipartFile image);
}
