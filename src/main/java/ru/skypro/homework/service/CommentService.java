package ru.skypro.homework.service;

import ru.skypro.homework.dto.CommentDTO;
import ru.skypro.homework.dto.CommentsDTO;
import ru.skypro.homework.dto.CreateOrUpdateCommentDTO;

public interface CommentService {
    CommentsDTO getComments(Integer adId);
    CommentDTO addComment(Integer adId, CreateOrUpdateCommentDTO comment, String username);
    CommentDTO updateComment(Integer adId, Integer commentId,
                             CreateOrUpdateCommentDTO comment, String username, boolean isAdmin);
    void deleteComment(Integer adId, Integer commentId, String username, boolean isAdmin);
}