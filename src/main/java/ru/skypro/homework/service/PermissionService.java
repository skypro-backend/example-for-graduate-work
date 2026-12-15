package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.model.AdsEntity;
import ru.skypro.homework.model.CommentsEntity;
import ru.skypro.homework.model.UsersEntity;
import ru.skypro.homework.repositories.UsersRepository;

@Service
@RequiredArgsConstructor
public class PermissionService {

    private final UsersRepository usersRepository;

    public void checkAdAccess(AdsEntity ad) {
        UsersEntity currentUser = getCurrentUser();
        if (!isAdmin() && !ad.getAuthorId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Вы не являетесь автором этого объявления и не администратором");
        }
    }

    public void checkCommentAccess(CommentsEntity comment) {
        UsersEntity currentUser = getCurrentUser();
        if (!isAdmin() && !comment.getUser().getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Вы не являетесь автором этого комментария и не администратором");
        }
    }

    public UsersEntity getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return usersRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Пользователь не найден"));
    }

    public boolean isAdmin() {
        return getCurrentUser().getRole() == Role.ADMIN;
    }

}
