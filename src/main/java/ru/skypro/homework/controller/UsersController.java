package ru.skypro.homework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.NewPassword;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.service.UsersService;

@Slf4j
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    @GetMapping("/me")
    public ResponseEntity<User> getUser() {
        log.info("Запрос данных текущего пользователя"
        + SecurityContextHolder.getContext().getAuthentication().getName()
        );
        return ResponseEntity.ok().body(usersService.getUser());
    }

    @PatchMapping("/me")
    public ResponseEntity<UpdateUser> updateUser(@RequestBody @Valid UpdateUser updateUser) {
        log.info("Обновление данных пользователя: {}", updateUser);
        return ResponseEntity.ok().body(usersService.updateUser(updateUser));
    }

    @PatchMapping("/me/image")
    public ResponseEntity<Void> updateUserImage(@RequestPart(value = "image", required = true) MultipartFile image) {
        log.info("Загрузка нового аватара для пользователя. Имя файла: {}", image.getOriginalFilename());
        usersService.updateUserImage(image);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/set_password")
    public ResponseEntity<Void> setPassword(@RequestBody @Valid NewPassword newPassword) {
        log.info("Запрос на смену пароля пользователя");
        usersService.setPassword(newPassword);
        return ResponseEntity.ok().build();
    }
}
