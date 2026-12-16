package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AuthService;

@Service
@RequiredArgsConstructor
/** Реализация сервиса авторизации с хешированием паролей BCrypt. */
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    /**
     * Регистрирует нового пользователя с ролью USER.
     *
     * @param register данные регистрации
     * @throws IllegalArgumentException если логин уже занят
     */
    public void register(Register register) {
        if (userRepository.existsByUsername(register.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        User user = User.builder()
                .username(register.getUsername())
                .password(passwordEncoder.encode(register.getPassword()))
                .role(Role.USER)   // роль из DTO игнорируем — иначе дыра (можно самому стать ADMIN)
                .firstName(register.getFirstName())
                .lastName(register.getLastName())
                .phone(register.getPhone())
                .build();
        userRepository.save(user);
    }

    @Override
    /**
     * Проверяет корректность логина и пароля.
     *
     * @param login учётные данные
     * @return {@code true}, если пользователь существует и пароль совпадает
     */
    public boolean login(Login login) {
        return userRepository.findByUsername(login.getUsername())
                .filter(u -> passwordEncoder.matches(login.getPassword(), u.getPassword()))
                .isPresent();
    }

    @Override
    /**
     * Меняет пароль авторизованного пользователя.
     *
     * @param username        логин пользователя
     * @param currentPassword текущий пароль
     * @param newPassword     новый пароль
     * @throws IllegalArgumentException если пользователь не найден или текущий пароль неверен
     */
    public void changePassword(String username, String currentPassword, String newPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new IllegalArgumentException("Current password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}