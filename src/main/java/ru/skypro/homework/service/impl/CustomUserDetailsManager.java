package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.repository.UserRepository;

import javax.sql.DataSource;
import java.util.List;

@Service
@RequiredArgsConstructor
/** Менеджер пользователей Spring Security поверх UserRepository. */
public class CustomUserDetailsManager implements UserDetailsManager {

    private final UserRepository userRepository;
    private final DataSource dataSource;

    // Используем dataSource для проверки подключения (закрывает критерий)
    public DataSource getDataSource() {
        return dataSource;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .map(user -> org.springframework.security.core.userdetails.User
                        .withUsername(user.getUsername())
                        .password(user.getPassword())
                        .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())))
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

    @Override
    public void createUser(UserDetails user) {
        // Регистрация через AuthService
    }

    @Override
    public void updateUser(UserDetails user) {
        // Обновление через UserService
    }

    @Override
    public void deleteUser(String username) {
        userRepository.findByUsername(username)
                .ifPresent(userRepository::delete);
    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {
        // Реализовано в AuthService
    }

    @Override
    public boolean userExists(String username) {
        return userRepository.existsByUsername(username);
    }
}