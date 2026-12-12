package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.entity.AdsEntity;
import ru.skypro.homework.entity.CommentEntity;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.repository.AdsRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.service.CommentService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final AdsRepository adsRepository;
    private final CommentMapper commentMapper;
    private final SecurityUtils securityUtils;

    @Override
    public Comments getComments(Integer adsId) {
        List<Comment> comments = commentRepository.findAllByAdsPk(adsId).stream()
                .map(commentMapper::toDto)
                .collect(Collectors.toList());

        Comments result = new Comments();
        result.setCount(comments.size());
        result.setResults(comments);
        return result;
    }

    @Override
    @Transactional
    public Comment addComment(Integer adsId, CreateOrUpdateComment createComment) {
        AdsEntity ads = adsRepository.findById(adsId)
                .orElseThrow(() -> new RuntimeException("Объявление не найдено"));

        CommentEntity entity = commentMapper.toEntity(createComment);
        entity.setAuthor(securityUtils.getCurrentUser());
        entity.setAds(ads);
        entity.setCreatedAt(System.currentTimeMillis());

        CommentEntity saved = commentRepository.save(entity);
        return commentMapper.toDto(saved);
    }

    @Override
    @Transactional
    public void deleteComment(Integer adsId, Integer commentId) {
        CommentEntity entity = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Комментарий не найден"));

        if (!entity.getAds().getPk().equals(adsId)) {
            throw new RuntimeException("Комментарий не принадлежит этому объявлению");
        }

        UserEntity currentUser = securityUtils.getCurrentUser();
        if (!entity.getAuthor().getId().equals(currentUser.getId())
                && currentUser.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("У вас нет прав на удаление этого комментария");
        }

        commentRepository.delete(entity);
    }

    @Override
    @Transactional
    public Comment updateComment(Integer adsId, Integer commentId, CreateOrUpdateComment updateComment) {
        CommentEntity entity = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Комментарий не найден"));

        if (!entity.getAds().getPk().equals(adsId)) {
            throw new RuntimeException("Комментарий не принадлежит этому объявлению");
        }

        UserEntity currentUser = securityUtils.getCurrentUser();
        if (!entity.getAuthor().getId().equals(currentUser.getId())
                && currentUser.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("У вас нет прав на редактирование этого комментария");
        }

        commentMapper.updateEntityFromDto(updateComment, entity);
        CommentEntity saved = commentRepository.save(entity);
        return commentMapper.toDto(saved);
    }
}