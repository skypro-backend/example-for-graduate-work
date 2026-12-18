package ru.skypro.homework.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.exception.CurrentPasswordIncorrectException;
import ru.skypro.homework.exception.UserNotFoundException;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.ImageService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit-тесты для UserServiceImpl.
 * Проверяют бизнес-логику сервиса пользователей без загрузки контекста Spring.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private ImageService imageService;

    private UserServiceImpl userService;
    private BCryptPasswordEncoder passwordEncoder;

    private UserModel testUser;
    private final String TEST_USERNAME = "testuser";

    @BeforeEach
    void setUp() {
        passwordEncoder = new BCryptPasswordEncoder();
        userService = new UserServiceImpl(userRepository, userMapper, passwordEncoder, imageService);

        testUser = new UserModel();
        testUser.setId(1);
        testUser.setUsername(TEST_USERNAME);
        testUser.setPassword(passwordEncoder.encode("currentPass123"));
        testUser.setFirstName("Test");
        testUser.setLastName("User");
        testUser.setRole(Role.USER);
    }

    @Test
    void setPassword_shouldUpdatePasswordWhenCurrentIsCorrect() {
        // Подготовка
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(testUser));

        // Выполнение
        userService.setPassword(TEST_USERNAME, "currentPass123", "newPass456");

        // Проверка
        ArgumentCaptor<UserModel> captor = ArgumentCaptor.forClass(UserModel.class);
        verify(userRepository).save(captor.capture());
        UserModel savedUser = captor.getValue();
        assertTrue(passwordEncoder.matches("newPass456", savedUser.getPassword()));
        assertFalse(passwordEncoder.matches("currentPass123", savedUser.getPassword()));
    }

    @Test
    void setPassword_shouldThrowWhenCurrentPasswordIsIncorrect() {
        // Подготовка
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(testUser));

        // Выполнение и проверка
        CurrentPasswordIncorrectException exception = assertThrows(
                CurrentPasswordIncorrectException.class,
                () -> userService.setPassword(TEST_USERNAME, "wrongPassword", "newPass456")
        );
        assertEquals(ErrorMessages.CURRENT_PASSWORD_INCORRECT, exception.getMessage());
    }

    @Test
    void setPassword_shouldThrowWhenUserNotFound() {
        // Подготовка
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.empty());

        // Выполнение и проверка
        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.setPassword(TEST_USERNAME, "currentPass123", "newPass456")
        );
        assertEquals(ErrorMessages.USER_NOT_FOUND, exception.getMessage());
    }

    @Test
    void getUser_shouldReturnUserWhenFound() {
        // Подготовка
        User expectedUser = new User();
        expectedUser.setEmail(TEST_USERNAME);
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(testUser));
        when(userMapper.toUserDTO(testUser)).thenReturn(expectedUser);

        // Выполнение
        Optional<User> result = userService.getUser(TEST_USERNAME);

        // Проверка
        assertTrue(result.isPresent());
        assertEquals(TEST_USERNAME, result.get().getEmail());
        verify(userMapper).toUserDTO(testUser);
    }

    @Test
    void getUser_shouldReturnEmptyWhenUserNotFound() {
        // Подготовка
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.empty());

        // Выполнение
        Optional<User> result = userService.getUser(TEST_USERNAME);

        // Проверка
        assertTrue(result.isEmpty());
        verify(userMapper, never()).toUserDTO(any());
    }

    @Test
    void updateUser_shouldReturnUpdatedUserWhenFound() {
        // Подготовка
        UpdateUser updateDto = new UpdateUser();
        updateDto.setFirstName("Updated");
        updateDto.setLastName("Name");
        updateDto.setPhone("+79991234567");

        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(testUser));
        doAnswer(invocation -> {
            UserModel user = invocation.getArgument(0);
            UpdateUser dto = invocation.getArgument(1);
            user.setFirstName(dto.getFirstName());
            user.setLastName(dto.getLastName());
            user.setPhone(dto.getPhone());
            return null;
        }).when(userMapper).updateUserFromDTO(any(UserModel.class), any(UpdateUser.class));

        // Выполнение
        Optional<UpdateUser> result = userService.updateUser(TEST_USERNAME, updateDto);

        // Проверка
        assertTrue(result.isPresent());
        verify(userRepository).save(any(UserModel.class));
    }

    @Test
    void updateUser_shouldReturnEmptyWhenUserNotFound() {
        // Подготовка
        UpdateUser updateDto = new UpdateUser();
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.empty());

        // Выполнение
        Optional<UpdateUser> result = userService.updateUser(TEST_USERNAME, updateDto);

        // Проверка
        assertTrue(result.isEmpty());
        verify(userRepository, never()).save(any());
    }

    @Test
    void updateUserImage_shouldUpdateImageWhenUserExists() {
        // Подготовка
        testUser.setImage("old_image.jpg");
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(testUser));
        when(imageService.saveImage(any())).thenReturn("new_image_uuid.jpg");

        // Выполнение
        userService.updateUserImage(TEST_USERNAME, null); // null вместо файла для unit-теста

        // Проверка
        verify(imageService).deleteImage("old_image.jpg");
        verify(imageService).saveImage(any());
        verify(userRepository).save(any(UserModel.class));
    }

    @Test
    void updateUserImage_shouldThrowWhenUserNotFound() {
        // Подготовка
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.empty());

        // Выполнение и проверка
        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.updateUserImage(TEST_USERNAME, null)
        );
        assertEquals(ErrorMessages.USER_NOT_FOUND, exception.getMessage());
    }
}
