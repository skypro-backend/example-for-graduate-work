package ru.skypro.homework.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.mapper.UserMapper;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit-тесты для AuthServiceImpl.
 * Проверяют логику регистрации, входа и загрузки пользователя для Spring Security.
 */
@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    private AuthServiceImpl authService;
    private BCryptPasswordEncoder passwordEncoder;

    private final String TEST_USERNAME = "testuser";

    @BeforeEach
    void setUp() {
        passwordEncoder = new BCryptPasswordEncoder();
        // Создаём сервис без JdbcTemplate
        authService = new AuthServiceImpl(userRepository, userMapper, passwordEncoder);
    }

    @Test
    void login_shouldReturnTrueWhenCredentialsAreValid() {
        // Подготовка
        String rawPassword = "password123";
        String encodedPassword = passwordEncoder.encode(rawPassword);

        UserModel user = new UserModel();
        user.setUsername(TEST_USERNAME);
        user.setPassword(encodedPassword);

        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(user));

        // Выполнение
        boolean result = authService.login(TEST_USERNAME, rawPassword);

        // Проверка
        assertTrue(result);
    }

    @Test
    void login_shouldReturnFalseWhenPasswordIsInvalid() {
        // Подготовка
        String encodedPassword = passwordEncoder.encode("correctPassword");

        UserModel user = new UserModel();
        user.setUsername(TEST_USERNAME);
        user.setPassword(encodedPassword);

        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(user));

        // Выполнение
        boolean result = authService.login(TEST_USERNAME, "wrongPassword");

        // Проверка
        assertFalse(result);
    }

    @Test
    void login_shouldReturnFalseWhenUserNotFound() {
        // Подготовка
        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.empty());

        // Выполнение
        boolean result = authService.login(TEST_USERNAME, "anyPassword");

        // Проверка
        assertFalse(result);
    }

    @Test
    void register_shouldRegisterNewUser() {
        // Подготовка
        Register registerDto = new Register();
        registerDto.setUsername("newuser");
        registerDto.setPassword("password123");
        registerDto.setFirstName("New");
        registerDto.setLastName("User");

        UserModel newUser = new UserModel();
        newUser.setUsername("newuser");

        when(userRepository.existsByUsername("newuser")).thenReturn(false);
        when(userMapper.toUserModel(registerDto)).thenReturn(newUser);
        when(userRepository.save(any(UserModel.class))).thenReturn(newUser);

        // Выполнение
        boolean result = authService.register(registerDto);

        // Проверка
        assertTrue(result);
        verify(userRepository).save(any(UserModel.class));
    }

    @Test
    void register_shouldSetDefaultUserRoleWhenNull() {
        // Подготовка
        Register registerDto = new Register();
        registerDto.setUsername("newuser");
        registerDto.setPassword("password123");
        registerDto.setRole(null);

        UserModel newUser = new UserModel();
        newUser.setUsername("newuser");

        when(userRepository.existsByUsername("newuser")).thenReturn(false);
        when(userMapper.toUserModel(registerDto)).thenReturn(newUser);
        when(userRepository.save(any(UserModel.class))).thenReturn(newUser);

        // Выполнение
        boolean result = authService.register(registerDto);

        // Проверка
        assertTrue(result);
        verify(userRepository).save(argThat(user -> user.getRole() == Role.USER));
    }

    @Test
    void register_shouldReturnFalseWhenUsernameExists() {
        // Подготовка
        Register registerDto = new Register();
        registerDto.setUsername("existinguser");
        registerDto.setPassword("password123");

        when(userRepository.existsByUsername("existinguser")).thenReturn(true);

        // Выполнение
        boolean result = authService.register(registerDto);

        // Проверка
        assertFalse(result);
        verify(userRepository, never()).save(any());
    }

    @Test
    void loadUserByUsername_shouldReturnUserDetailsWhenFound() {
        // Подготовка
        UserModel user = new UserModel();
        user.setUsername(TEST_USERNAME);
        user.setPassword(passwordEncoder.encode("password123"));
        user.setRole(Role.USER);

        when(userRepository.findByUsername(TEST_USERNAME)).thenReturn(Optional.of(user));

        // Выполнение
        UserDetails result = authService.loadUserByUsername(TEST_USERNAME);

        // Проверка
        assertNotNull(result);
        assertEquals(TEST_USERNAME, result.getUsername());
        assertTrue(result.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_USER")));
    }

    @Test
    void loadUserByUsername_shouldThrowWhenUserNotFound() {
        // Подготовка
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        // Выполнение и проверка
        assertThrows(
                UsernameNotFoundException.class,
                () -> authService.loadUserByUsername("unknown")
        );
    }
}
