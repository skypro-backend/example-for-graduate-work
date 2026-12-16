package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.skypro.homework.dto.NewPassword;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.ImageEntity;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.UserRepository;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final ImageService imageService;

    public User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity entity = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toDto(entity);
    }

    public UpdateUser updateUser(UpdateUser dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity entity = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setPhone(dto.getPhone());
        userRepository.save(entity);
        return dto;
    }

    public void setPassword(NewPassword newPassword) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity entity = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(newPassword.getCurrentPassword(), entity.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        entity.setPassword(passwordEncoder.encode(newPassword.getNewPassword()));
        userRepository.save(entity);
    }

    public void updateUserImage(MultipartFile image) throws IOException {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity entity = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        ImageEntity savedImage = imageService.saveImage(image);
        entity.setImage(imageService.getImageUrl(savedImage.getId()));
        userRepository.save(entity);
    }
}