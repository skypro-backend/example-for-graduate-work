package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.NewPassword;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.service.UserService;

import javax.validation.Valid;
import java.security.Principal;
import java.util.Optional;

/**
 * Контроллер управления профилем пользователя.
 * Обрабатывает запросы на получение, обновление профиля и загрузку аватара.
 */
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    /** Сервис управления пользователями */
    private final UserService userService;

    /**
     * Обновление пароля пользователя.
     * @param newPassword объект с текущим и новым паролем
     * @param principal текущий авторизованный пользователь
     */
    @Operation(summary = "Обновление пароля")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пароль обновлён"),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён", content = @Content)
    })
    @PostMapping("/set_password")
    public ResponseEntity<Void> setPassword(@RequestBody @Valid NewPassword newPassword, @Parameter(hidden = true) Principal principal) {
        userService.setPassword(principal.getName(), newPassword.getCurrentPassword(), newPassword.getNewPassword());
        return ResponseEntity.ok().build();
    }

    /**
     * Получение информации о текущем авторизованном пользователе.
     * @param principal текущий авторизованный пользователь
     * @return информация о пользователе или 401
     */
    @Operation(summary = "Получение информации об авторизованном пользователе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Информация о пользователе",
                    content = @Content(schema = @Schema(implementation = User.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content)
    })
    @GetMapping("/me")
    public ResponseEntity<User> getUser(@Parameter(hidden = true) Principal principal) {
        Optional<User> result = userService.getUser(principal.getName());
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    /**
     * Обновление информации о текущем пользователе.
     * @param updateUser объект с обновляемыми данными
     * @param principal текущий авторизованный пользователь
     * @return обновлённый профиль или 401
     */
    @Operation(summary = "Обновление информации об авторизованном пользователе")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Информация обновлена",
                    content = @Content(schema = @Schema(implementation = UpdateUser.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content)
    })
    @PatchMapping("/me")
    public ResponseEntity<UpdateUser> updateUser(@RequestBody @Valid UpdateUser updateUser, @Parameter(hidden = true) Principal principal) {
        Optional<UpdateUser> result = userService.updateUser(principal.getName(), updateUser);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    /**
     * Обновление аватара текущего пользователя.
     * @param image файл аватара
     * @param principal текущий авторизованный пользователь
     */
    @Operation(summary = "Обновление аватара авторизованного пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Аватар обновлён"),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content)
    })
    @PatchMapping("/me/image")
    public ResponseEntity<Void> updateUserImage(@Parameter(description = "файл аватара") @RequestParam("image") MultipartFile image, @Parameter(hidden = true) Principal principal) {
        userService.updateUserImage(principal.getName(), image);
        return ResponseEntity.ok().build();
    }
}
