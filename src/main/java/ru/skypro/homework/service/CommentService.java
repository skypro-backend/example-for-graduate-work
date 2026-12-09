package ru.skypro.homework.service;

import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

import java.util.Optional;

public interface CommentService {

    Comments getComments(Integer adId);

    Comment addComment(Integer adId, CreateOrUpdateComment comment, String username);

    Optional<Comment> updateComment(Integer adId, Integer commentId, CreateOrUpdateComment comment, String username);

    void deleteComment(Integer adId, Integer commentId, String username);
}
