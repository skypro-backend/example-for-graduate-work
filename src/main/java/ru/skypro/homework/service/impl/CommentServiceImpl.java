package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.CommentDTO;
import ru.skypro.homework.dto.CommentsDTO;
import ru.skypro.homework.dto.CreateOrUpdateCommentDTO;
import ru.skypro.homework.entity.Ad;
import ru.skypro.homework.entity.Comment;
import ru.skypro.homework.entity.User;
import ru.skypro.homework.exception.NotFoundException;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.CommentService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
/** Реализация сервиса комментариев с проверкой прав владения. */
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Override
    /**
     * Возвращает список комментариев объявления.
     *
     * @param adId идентификатор объявления
     * @return DTO списка комментариев с количеством
     * @throws ru.skypro.homework.exception.NotFoundException если объявление не найдено
     */
    public CommentsDTO getComments(Integer adId) {
        if (!adRepository.existsById(adId)) {
            throw new NotFoundException("Ad not found: " + adId);
        }
        List<CommentDTO> results = commentRepository.findByAdId(adId).stream()
                .map(commentMapper::toDTO)
                .collect(Collectors.toList());
        return new CommentsDTO(results.size(), results);
    }

    @Override
    /**
     * Добавляет комментарий к объявлению от имени пользователя.
     *
     * @param adId     идентификатор объявления
     * @param comment  DTO с текстом комментария
     * @param username логин автора комментария
     * @return созданный комментарий
     */
    public CommentDTO addComment(Integer adId, CreateOrUpdateCommentDTO comment, String username) {
        Ad ad = adRepository.findById(adId)
                .orElseThrow(() -> new NotFoundException("Ad not found: " + adId));
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("Author not found"));
        Comment entity = Comment.builder()
                .text(comment.getText())
                .author(author)
                .ad(ad)
                .build();
        return commentMapper.toDTO(commentRepository.save(entity));
    }

    @Override
    /**
     * Обновляет текст комментария. Разрешено только автору или администратору.
     *
     * @param adId      идентификатор объявления
     * @param commentId идентификатор комментария
     * @param comment   новые данные
     * @param username  логин текущего пользователя
     * @param isAdmin   флаг роли ADMIN
     * @return обновлённый комментарий
     */
    public CommentDTO updateComment(Integer adId, Integer commentId,
                                    CreateOrUpdateCommentDTO comment, String username, boolean isAdmin) {
        Comment entity = findOwnedComment(adId, commentId);
        checkOwnership(entity, username, isAdmin);
        entity.setText(comment.getText());
        return commentMapper.toDTO(commentRepository.save(entity));
    }

    @Override
    /**
     * Удаляет комментарий. Разрешено только автору или администратору.
     *
     * @param adId      идентификатор объявления
     * @param commentId идентификатор комментария
     * @param username  логин текущего пользователя
     * @param isAdmin   флаг роли ADMIN
     */
    public void deleteComment(Integer adId, Integer commentId, String username, boolean isAdmin) {
        Comment entity = findOwnedComment(adId, commentId);
        checkOwnership(entity, username, isAdmin);
        commentRepository.delete(entity);
    }

    private Comment findOwnedComment(Integer adId, Integer commentId) {
        Comment entity = commentRepository.findById(commentId)
                .orElseThrow(() -> new NotFoundException("Comment not found: " + commentId));
        if (!entity.getAd().getId().equals(adId)) {
            throw new NotFoundException("Comment does not belong to ad: " + adId);
        }
        return entity;
    }

    private void checkOwnership(Comment comment, String username, boolean isAdmin) {
        if (!isAdmin && !comment.getAuthor().getUsername().equals(username)) {
            throw new AccessDeniedException("Not authorized to modify this comment");
        }
    }
}