package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.UpdateUserDTO;
import ru.skypro.homework.dto.UserDTO;
/** Сервис работы с профилем пользователя. */
public interface UserService {
    /**
     * Возвращает профиль авторизованного пользователя.
     *
     * @param username логин пользователя
     * @return DTO профиля
     */
    UserDTO getCurrentUser(String username);

    /**
     * Обновляет имя, фамилию и телефон пользователя.
     *
     * @param username   логин пользователя
     * @param updateUser новые данные профиля
     */
    void updateCurrentUser(String username, UpdateUserDTO updateUser);

    /**
     * Возвращает байты аватара пользователя.
     *
     * @param userId идентификатор пользователя
     * @return байты аватара или {@code null}, если не задан
     * @throws ru.skypro.homework.exception.NotFoundException если пользователь не найден
     */
    byte[] getImage(Integer userId);

    /**
     * Обновляет аватар авторизованного пользователя.
     *
     * @param username логин пользователя
     * @param image    загружаемый файл-аватар
     */
    void updateImage(String username, MultipartFile image);
}