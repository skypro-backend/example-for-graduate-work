package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AuthService;

import java.util.Collections;

/**
 * Реализация сервиса аутентификации и регистрации.
 * Обрабатывает вход, регистрацию и загрузку пользователя для Spring Security.
 * Использует JPA для всех операций с БД.
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService, UserDetailsService {

    /** JPA-репозиторий пользователей */
    private final UserRepository userRepository;
    /** Маппер для преобразования между DTO и Entity */
    private final UserMapper userMapper;
    /** Кодировщик паролей BCrypt */
    private final PasswordEncoder passwordEncoder;

    /**
     * Проверка учётных данных пользователя.
     * Сравнивает переданный пароль с хешем в БД через BCrypt.
     */
    @Override
    public boolean login(String userName, String password) {
        return userRepository.findByUsername(userName)
                .map(user -> passwordEncoder.matches(password, user.getPassword()))
                .orElse(false);
    }

    /**
     * Регистрация нового пользователя.
     * Проверяет уникальность имени, шифрует пароль и сохраняет пользователя.
     */
    @Override
    @Transactional
    public boolean register(Register register) {
        if (userRepository.existsByUsername(register.getUsername())) {
            return false;
        }
        UserModel user = userMapper.toUserModel(register);
        // Шифруем пароль перед сохранением
        user.setPassword(passwordEncoder.encode(register.getPassword()));
        // По умолчанию роль USER
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }
        userRepository.save(user);
        return true;
    }

    /**
     * Загрузка пользователя для Spring Security.
     * Использует JPA-репозиторий для получения данных пользователя.
     */
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(ErrorMessages.USER_NOT_FOUND_WITH_USERNAME + username));
        // Используем пароль из JPA-сущности
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );
    }
}
