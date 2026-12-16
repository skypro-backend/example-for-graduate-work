package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.skypro.homework.dto.Login;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.impl.AuthServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void register_shouldSaveUserWithUserRole() {
        // given
        Register register = new Register();
        register.setUsername("ivan");
        register.setPassword("password123");
        register.setFirstName("Иван");
        register.setLastName("Иванов");
        register.setPhone("+7(900)123-45-67");
        register.setRole(Role.ADMIN); // даже если клиент просит ADMIN

        when(userRepository.existsByUsername("ivan")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encoded");

        // when
        authService.register(register);

        // then
        verify(userRepository).save(argThat(user ->
                user.getRole() == Role.USER && // всегда USER
                        user.getUsername().equals("ivan")
        ));
    }

    @Test
    void register_shouldThrowExceptionIfUsernameExists() {
        // given
        Register register = new Register();
        register.setUsername("ivan");
        when(userRepository.existsByUsername("ivan")).thenReturn(true);

        // when & then
        assertThrows(IllegalArgumentException.class, () -> authService.register(register));
    }

    @Test
    void login_shouldReturnTrueWhenCredentialsValid() {
        // given
        Login login = new Login();
        login.setUsername("ivan");
        login.setPassword("password123");

        User user = User.builder()
                .username("ivan")
                .password("encoded")
                .build();

        when(userRepository.findByUsername("ivan")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password123", "encoded")).thenReturn(true);

        // when
        boolean result = authService.login(login);

        // then
        assertTrue(result);
    }

    @Test
    void login_shouldReturnFalseWhenPasswordInvalid() {
        // given
        Login login = new Login();
        login.setUsername("ivan");
        login.setPassword("wrong");

        User user = User.builder()
                .username("ivan")
                .password("encoded")
                .build();

        when(userRepository.findByUsername("ivan")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong", "encoded")).thenReturn(false);

        // when
        boolean result = authService.login(login);

        // then
        assertFalse(result);
    }

    @Test
    void changePassword_shouldUpdatePassword() {
        // given
        User user = User.builder()
                .username("ivan")
                .password("oldEncoded")
                .build();

        when(userRepository.findByUsername("ivan")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("oldPass", "oldEncoded")).thenReturn(true);
        when(passwordEncoder.encode("newPass")).thenReturn("newEncoded");

        // when
        authService.changePassword("ivan", "oldPass", "newPass");

        // then
        verify(userRepository).save(argThat(u -> u.getPassword().equals("newEncoded")));
    }

    @Test
    void changePassword_shouldThrowExceptionWhenCurrentPasswordWrong() {
        // given
        User user = User.builder()
                .username("ivan")
                .password("oldEncoded")
                .build();

        when(userRepository.findByUsername("ivan")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong", "oldEncoded")).thenReturn(false);

        // when & then
        assertThrows(IllegalArgumentException.class,
                () -> authService.changePassword("ivan", "wrong", "newPass"));
    }
}