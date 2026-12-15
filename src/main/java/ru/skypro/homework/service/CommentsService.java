package ru.skypro.homework.service;

import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

public interface CommentsService {
    Comments getComments(Integer ad);

    Comment addComment(Integer id, CreateOrUpdateComment dto);

    Comment updateComment(Integer adId, Integer commentId, CreateOrUpdateComment dto);

    void deleteComment(Integer adId, Integer commentId);


}