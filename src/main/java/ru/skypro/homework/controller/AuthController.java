package ru.skypro.homework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.NewPassword;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.service.AuthService;

@Slf4j //заменяет импорт
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor // пишет конструктор для финал полей
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid Login login) { //@Valid запускает валидацию в классе объекта (проверка на null и прочее)
        if (authService.login(login.getUsername(), login.getPassword())) {
            log.info("Авторизация пользователя");
            return ResponseEntity.ok().build();
        } else {
            log.error("Авторизация пользователя провалена");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid Register register) {
        if (authService.register(register)) {
            log.info("Регистрация пользователя");
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } else {
            log.error("Регистрация пользователя не выполнена");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}