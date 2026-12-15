package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;

@Service("securityService")
@RequiredArgsConstructor
/**
 * Вспомогательный сервис для проверки прав доступа.
 * Используется в аннотациях @PreAuthorize для проверки того,
 * является ли текущий пользователь владельцем ресурса.
 */
public class SecurityService {

    private final AdRepository adRepository;
    private final CommentRepository commentRepository;

    public boolean isAdOwner(Integer adId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) return false;

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return true;
        }

        return adRepository.findById(adId)
                .map(ad -> ad.getAuthor().getEmail().equals(auth.getName()))
                .orElse(false);
    }

    public boolean isCommentOwner(Integer commentId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) return false;

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return true;
        }

        return commentRepository.findById(commentId)
                .map(comment -> comment.getAuthor().getEmail().equals(auth.getName()))
                .orElse(false);
    }
}