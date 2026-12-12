package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AuthService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public boolean login(Login login) {
        return userRepository.findByEmail(login.getUsername())
                .map(user -> passwordEncoder.matches(login.getPassword(), user.getPassword()))
                .orElse(false);
    }

    @Override
    public boolean register(Register register) {

        if (userRepository.findByEmail(register.getUsername()).isPresent()) {
            return false;
        }

        UserEntity user = userMapper.toEntity(register);
        user.setPassword(passwordEncoder.encode(register.getPassword()));
        user.setRole(ru.skypro.homework.dto.Role.USER);
        userRepository.save(user);
        return true;
    }
}