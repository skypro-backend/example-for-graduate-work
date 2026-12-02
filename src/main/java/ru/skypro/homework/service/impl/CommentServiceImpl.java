package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.*;
import ru.skypro.homework.entity.AdEntity;
import ru.skypro.homework.entity.CommentEntity;
import ru.skypro.homework.entity.UserEntity;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.CommentService;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Override
    public Comments getComments(Integer adId) {
        List<Comment> comments = commentRepository.findAllByAdPk(adId).stream()
                .map(commentMapper::toDto)
                .collect(Collectors.toList());

        Comments response = new Comments();
        response.setCount(comments.size());
        response.setResults(comments);
        return response;
    }

    @Override
    public Comment addComment(Integer adId, String email, CreateOrUpdateComment createComment) {
        AdEntity ad = adRepository.findById(adId)
                .orElseThrow(() -> new RuntimeException("Объявление не найдено"));
        UserEntity author = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        CommentEntity commentEntity = commentMapper.toEntity(createComment);
        commentEntity.setAd(ad);
        commentEntity.setAuthor(author);
        commentEntity.setCreatedAt(Instant.now().toEpochMilli());

        CommentEntity saved = commentRepository.save(commentEntity);
        return commentMapper.toDto(saved);
    }

    @Override
    public void deleteComment(Integer adId, Integer commentId) {
        commentRepository.deleteById(commentId);
    }

    @Override
    public Comment updateComment(Integer adId, Integer commentId, CreateOrUpdateComment updateComment) {
        CommentEntity comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Комментарий не найден"));

        comment.setText(updateComment.getText());
        CommentEntity saved = commentRepository.save(comment);
        return commentMapper.toDto(saved);
    }
}