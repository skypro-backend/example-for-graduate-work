package ru.skypro.homework.service;

import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

/**
 * Сервис для работы с комментариями.
 * Содержит бизнес-логику по созданию, редактированию и удалению комментариев.
 */
public interface CommentService {
    /**
     * Получает все комментарии к объявлению.
     * @param adId ID объявления.
     * @return объект {@link Comments} с количеством и списком комментариев.
     */
    Comments getComments(Integer adId);
    /**
     * Добавляет комментарий к объявлению.
     * @param adId ID объявления.
     * @param email email автора комментария.
     * @param createComment DTO с текстом комментария.
     * @return созданный комментарий.
     */
    Comment addComment(Integer adId, String email, CreateOrUpdateComment createComment);
    /**
     * Удаляет комментарий.
     * @param adId ID объявления.
     * @param commentId ID комментария.
     */
    void deleteComment(Integer adId, Integer commentId);
    /**
     * Обновляет текст комментария.
     * @param adId ID объявления.
     * @param commentId ID комментария.
     * @param updateComment DTO с новым текстом.
     * @return обновленный комментарий.
     */
    Comment updateComment(Integer adId, Integer commentId, CreateOrUpdateComment updateComment);
}