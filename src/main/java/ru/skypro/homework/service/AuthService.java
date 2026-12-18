package ru.skypro.homework.service;

import ru.skypro.homework.dto.Register;

/**
 * Сервис аутентификации и регистрации пользователей.
 * Реализует вход, регистрацию и загрузку пользователя для Spring Security.
 */
public interface AuthService {
    /**
     * Проверка учётных данных пользователя.
     * @param userName имя пользователя
     * @param password пароль
     * @return true если учётные данные верны
     */
    boolean login(String userName, String password);

    /**
     * Регистрация нового пользователя.
     * @param register данные для регистрации
     * @return true если регистрация успешна
     */
    boolean register(Register register);
}
