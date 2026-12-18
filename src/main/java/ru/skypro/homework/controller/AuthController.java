package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.skypro.homework.config.JwtUtil;
import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.AuthService;

import javax.validation.Valid;
import java.util.Map;

/**
 * Контроллер аутентификации и регистрации пользователей.
 * Обрабатывает запросы на вход (login) и регистрацию (register).
 * Возвращает JWT токен при успешной авторизации.
 */
@Slf4j
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
public class AuthController {

    /** Сервис аутентификации и регистрации */
    private final AuthService authService;
    /** JPA-репозиторий пользователей для получения роли */
    private final UserRepository userRepository;

    /**
     * Авторизация пользователя по логину и паролю.
     * При успешной авторизации возвращает JWT токен.
     * @param login объект с логином и паролем
     * @return 200 OK с JWT токеном, 401 при неверных данных
     */
    @Operation(summary = "Авторизация пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешная авторизация",
                    content = @Content(schema = @Schema(implementation = Map.class))),
            @ApiResponse(responseCode = "401", description = "Неверные учётные данные", content = @Content)
    })
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Login login) {
        if (authService.login(login.getUsername(), login.getPassword())) {
            UserModel user = userRepository.findByUsername(login.getUsername()).orElse(null);
            String role = user != null ? user.getRole().name() : "USER";
            String token = JwtUtil.generateToken(login.getUsername(), role);
            return ResponseEntity.ok(Map.of("token", "Bearer " + token));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    /**
     * Регистрация нового пользователя.
     * @param register объект с данными для регистрации
     * @return 201 Created при успешной регистрации, 400 при ошибках
     */
    @Operation(summary = "Регистрация пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Пользователь зарегистрирован"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные или пользователь уже существует", content = @Content)
    })
    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody Register register) {
        if (authService.register(register)) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
