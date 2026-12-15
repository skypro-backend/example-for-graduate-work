package ru.skypro.homework.service;

import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;

/**
 * Сервис для авторизации и регистрации пользователей.
 */
public interface AuthService {

    /**
     * Проверить логин и пароль пользователя.
     *
     * @param login DTO с логином и паролем
     * @return true, если данные верны, иначе false
     */
    boolean login(Login login);

    /**
     * Зарегистрировать нового пользователя.
     *
     * @param register DTO с данными для регистрации
     * @return true, если регистрация успешна, иначе false
     */
    boolean register(Register register);
}