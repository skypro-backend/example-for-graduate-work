package ru.skypro.homework.service;

import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.NewPasswordDTO;
import ru.skypro.homework.dto.Register;
/** Сервис авторизации и регистрации. */
public interface AuthService {
    /**
     * Регистрирует нового пользователя с ролью USER.
     *
     * @param register данные регистрации
     * @throws IllegalArgumentException если логин уже занят
     */
    void register(Register register);

    /**
     * Проверяет корректность логина и пароля.
     *
     * @param login учётные данные
     * @return {@code true}, если пользователь существует и пароль совпадает
     */
    boolean login(Login login);

    /**
     * Меняет пароль авторизованного пользователя.
     *
     * @param username        логин пользователя
     * @param currentPassword текущий пароль
     * @param newPassword     новый пароль
     * @throws IllegalArgumentException если пользователь не найден или текущий пароль неверен
     */
    void changePassword(String username, String currentPassword, String newPassword);
}