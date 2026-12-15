package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;

/**
 * Сервис для работы с пользователями.
 * Содержит методы получения и обновления профиля, смены пароля и обновления аватара.
 */
public interface UserService {

    /**
     * Получить информацию о текущем авторизованном пользователе.
     *
     * @return DTO с данными пользователя
     */
    User getUser();

    /**
     * Обновить информацию о текущем авторизованном пользователе.
     *
     * @param updateUser DTO с новыми данными (имя, фамилия, телефон)
     * @return обновлённый DTO пользователя
     */
    UpdateUser updateUser(UpdateUser updateUser);

    /**
     * Сменить пароль текущего пользователя.
     *
     * @param currentPassword текущий пароль
     * @param newPassword     новый пароль
     */
    void setPassword(String currentPassword, String newPassword);

    /**
     * Обновить аватар текущего пользователя.
     *
     * @param image файл изображения
     */
    void updateUserImage(MultipartFile image);
}