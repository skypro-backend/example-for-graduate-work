package ru.skypro.homework.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.model.AdEntity;
import ru.skypro.homework.model.CommentEntity;
import ru.skypro.homework.model.UserEntity;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    private UserEntity getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Comments getCommentsByAdId(Long adId) {
        List<Comment> comments = commentRepository.findAllByAdId(adId).stream()
                .map(commentMapper::toDto)
                .collect(Collectors.toList());
        Comments result = new Comments();
        result.setCount(comments.size());
        result.setResults(comments);
        return result;
    }

    public Comment addComment(Long adId, CreateOrUpdateComment dto) {
        UserEntity author = getCurrentUser();
        AdEntity ad = adRepository.findById(adId)
                .orElseThrow(() -> new RuntimeException("Ad not found"));
        CommentEntity entity = new CommentEntity();
        entity.setText(dto.getText());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setAuthor(author);
        entity.setAd(ad);
        CommentEntity saved = commentRepository.save(entity);
        return commentMapper.toDto(saved);
    }

    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id).map(commentMapper::toDto);
    }

    public void deleteComment(Long id) {
        CommentEntity comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        UserEntity current = getCurrentUser();
        if (!comment.getAuthor().getId().equals(current.getId())
                && !current.getRole().name().equals("ADMIN")) {
            throw new AccessDeniedException("You are not owner");
        }
        commentRepository.delete(comment);
    }

    public Optional<Comment> updateComment(Long id, CreateOrUpdateComment dto) {
        return commentRepository.findById(id).map(comment -> {
            UserEntity current = getCurrentUser();
            if (!comment.getAuthor().getId().equals(current.getId())
                    && !current.getRole().name().equals("ADMIN")) {
                throw new AccessDeniedException("You are not owner");
            }
            comment.setText(dto.getText());
            return commentMapper.toDto(commentRepository.save(comment));
        });
    }
}