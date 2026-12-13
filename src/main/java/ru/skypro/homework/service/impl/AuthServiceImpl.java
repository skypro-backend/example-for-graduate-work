package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.model.UsersEntity;
import ru.skypro.homework.repositories.UsersRepository;
import ru.skypro.homework.service.AuthService;

@Service
@RequiredArgsConstructor // генерит конструктор на поля final
public class AuthServiceImpl implements AuthService {

//    private final UserDetailsManager manager;
    private final UsersRepository usersRepository;
    private final PasswordEncoder encoder;

    @Override
    public boolean login(String userName, String password) {
        return usersRepository.findByEmail(userName)
                .map(user -> encoder.matches(password, user.getPassword()))
                .orElse(false);
    }

    @Override
    @Transactional
    public boolean register(Register register) {
        if (usersRepository.findByEmail(register.getUsername()).isPresent()) {
            return false;
        }

        UsersEntity user = new UsersEntity();
        user.setEmail(register.getUsername());
        user.setPassword(encoder.encode(register.getPassword()));
        user.setFirstName(register.getFirstName());
        user.setLastName(register.getLastName());
        user.setPhone(register.getPhone());
        user.setRole(
//                register.getRole() != null ? register.getRole() :
                        Role.USER);

        usersRepository.save(user);
        return true;
    }

//    @Override
//    public boolean register(Register register) {
//        if (manager.userExists(register.getUsername())) {
//            return false;
//        }
//        manager.createUser(
//                User.builder()
//                        .passwordEncoder(this.encoder::encode) //закодирует передаваемый пароль BCrypt'ом перед сохранением
//                        .password(register.getPassword())
//                        .username(register.getUsername())
//                        .roles(register.getRole().name())
//                        .build());
//        return true;
//    }

}
