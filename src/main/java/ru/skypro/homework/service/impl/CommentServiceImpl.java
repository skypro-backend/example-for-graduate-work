package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.CommentModel;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.repository.UserRepository;
import ru.skypro.homework.service.CommentService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    @Override
    @Transactional(readOnly = true)
    public Comments getComments(Integer adId) {
        List<CommentModel> comments = commentRepository.findByAdId(adId);
        long count = commentRepository.countByAdId(adId);
        return wrapComments(comments, count);
    }

    @Override
    @Transactional
    public Comment addComment(Integer adId, CreateOrUpdateComment createOrUpdateComment, String username) {
        UserModel author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.USER_NOT_FOUND));
        AdModel ad = adRepository.findById(adId)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.AD_NOT_FOUND));
        CommentModel commentEntity = commentMapper.toCommentModel(createOrUpdateComment, author, ad);
        commentRepository.save(commentEntity);
        return commentMapper.toCommentDTO(commentEntity);
    }

    @Override
    @Transactional
    public Optional<Comment> updateComment(Integer adId, Integer commentId, CreateOrUpdateComment createOrUpdateComment, String username) {
        return commentRepository.findById(commentId)
                .filter(comment -> comment.getAd().getId().equals(adId))
                .filter(comment -> isCommentAuthorOrAdmin(comment, username))
                .map(comment -> {
                    commentMapper.updateCommentFromDTO(comment, createOrUpdateComment);
                    commentRepository.save(comment);
                    return commentMapper.toCommentDTO(comment);
                });
    }

    @Override
    @Transactional
    public void deleteComment(Integer adId, Integer commentId, String username) {
        CommentModel comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException(ErrorMessages.COMMENT_NOT_FOUND));
        if (comment.getAd() == null || !comment.getAd().getId().equals(adId)) {
            throw new RuntimeException(ErrorMessages.COMMENT_NOT_BELONG_TO_AD);
        }
        if (!isCommentAuthorOrAdmin(comment, username)) {
            throw new AccessDeniedException(ErrorMessages.ACCESS_DENIED);
        }
        commentRepository.delete(comment);
    }

    private Comments wrapComments(List<CommentModel> comments, long total) {
        Comments result = new Comments();
        result.setCount((int) total);
        result.setResults(comments.stream()
                .map(commentMapper::toCommentDTO)
                .collect(java.util.stream.Collectors.toList()));
        return result;
    }

    private boolean isCommentAuthorOrAdmin(CommentModel comment, String username) {
        if (comment.getAuthor() == null || !comment.getAuthor().getUsername().equals(username)) {
            return userRepository.findByUsername(username)
                    .map(user -> user.getRole() == Role.ADMIN)
                    .orElse(false);
        }
        return true;
    }
}
