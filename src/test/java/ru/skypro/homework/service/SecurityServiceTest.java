package ru.skypro.homework.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import ru.skypro.homework.entity.AdEntity;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.repository.AdRepository;
import java.util.Collection;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SecurityServiceTest {

    @Mock
    private AdRepository adRepository;

    @InjectMocks
    private SecurityService securityService;

    @Test
    void isAdOwner_ShouldReturnFalse_WhenUserIsNotAuthor() {

        Integer adId = 1;
        String currentUserName = "user1@mail.ru";
        String authorName = "author@mail.ru";

        UserEntity author = new UserEntity();
        author.setEmail(authorName);

        AdEntity ad = new AdEntity();
        ad.setAuthor(author);

        when(adRepository.findById(adId)).thenReturn(Optional.of(ad));

        Authentication auth = mock(Authentication.class);
        when(auth.isAuthenticated()).thenReturn(true);
        when(auth.getName()).thenReturn(currentUserName);
        when(auth.getAuthorities()).thenReturn((Collection) Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));

        SecurityContext context = mock(SecurityContext.class);
        when(context.getAuthentication()).thenReturn(auth);
        SecurityContextHolder.setContext(context);

        boolean isOwner = securityService.isAdOwner(adId);

        assertFalse(isOwner, "Пользователь не должен быть владельцем чужого объявления");
    }
}