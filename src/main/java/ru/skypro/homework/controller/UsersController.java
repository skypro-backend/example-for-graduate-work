package ru.skypro.homework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.jspecify.annotations.Nullable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.NewPassword;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;

@Slf4j
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
public class UsersController {

    @GetMapping("/users/me")
    public ResponseEntity<User> getUser() {
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/users/me")
    public ResponseEntity<UpdateUser> updateUser(@RequestBody(required = false) @Nullable @Valid UpdateUser updateUser) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/users/me/image")
    public ResponseEntity<Void> updateUserImage(@RequestPart(value = "image", required = true) MultipartFile image) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/users/set_password")
    public ResponseEntity<Void> setPassword(@RequestBody(required = false) @Nullable @Valid NewPassword newPassword) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
