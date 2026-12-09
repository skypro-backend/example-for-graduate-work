package ru.skypro.homework.service;

import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.dto.NewPassword;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

/**
 * Сервис для работы с пользователями.
 * Содержит бизнес-логику по получению и обновлению профиля, а также смене пароля.
 */
public interface UserService {
    /**
     * Получает информацию о пользователе по email.
     * @param email email пользователя.
     * @return DTO {@link User}.
     */
    User getUser(String email);
    /**
     * Обновляет информацию о пользователе.
     * @param email email пользователя.
     * @param updateUser DTO с новыми данными.
     * @return обновленный DTO {@link UpdateUser}.
     */
    UpdateUser updateUser(String email, UpdateUser updateUser);
    /**
     * Меняет пароль пользователя.
     * @param email email пользователя.
     * @param newPassword DTO с текущим и новым паролем.
     */
    void updatePassword(String email, NewPassword newPassword);
    /**
     * Обновляет аватар пользователя.
     * @param email email пользователя.
     * @param image новая картинка аватара.
     * @throws IOException если произошла ошибка при сохранении файла.
     */
    void updateUserImage(String email, MultipartFile image) throws IOException;
    /**
     * Получает байты аватара пользователя для отдачи клиенту.
     * @param email email пользователя.
     * @return массив байтов картинки.
     * @throws IOException если произошла ошибка при чтении файла.
     */
    byte[] getUserImage(String email) throws IOException;
}