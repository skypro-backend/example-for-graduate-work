package ru.skypro.homework.service;

import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

/**
 * Сервис для работы с комментариями.
 * Содержит методы получения, добавления, обновления и удаления комментариев.
 */
public interface CommentService {

    /**
     * Получить все комментарии к объявлению.
     *
     * @param adsId идентификатор объявления
     * @return объект Comments со списком комментариев
     */
    Comments getComments(Integer adsId);

    /**
     * Добавить комментарий к объявлению.
     *
     * @param adsId         идентификатор объявления
     * @param createComment DTO с текстом комментария
     * @return созданный комментарий в виде DTO
     */
    Comment addComment(Integer adsId, CreateOrUpdateComment createComment);

    /**
     * Удалить комментарий.
     * Удалить может только автор или администратор.
     *
     * @param adsId     идентификатор объявления
     * @param commentId идентификатор комментария
     */
    void deleteComment(Integer adsId, Integer commentId);

    /**
     * Обновить комментарий.
     *
     * @param adsId         идентификатор объявления
     * @param commentId     идентификатор комментария
     * @param updateComment DTO с новым текстом
     * @return обновлённый комментарий в виде DTO
     */
    Comment updateComment(Integer adsId, Integer commentId, CreateOrUpdateComment updateComment);
}