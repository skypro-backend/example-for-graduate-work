package ru.skypro.homework.service;

import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;

import java.util.Optional;

/**
 * Сервис управления комментариями.
 * Реализует бизнес-логику CRUD-операций для комментариев с проверкой прав доступа.
 */
public interface CommentService {

    /**
     * Получение комментариев к объявлению.
     * @param adId ID объявления
     * @return список комментариев
     */
    Comments getComments(Integer adId);

    /**
     * Создание комментария к объявлению.
     * @param adId ID объявления
     * @param comment текст комментария
     * @param username имя автора
     * @return созданный комментарий
     */
    Comment addComment(Integer adId, CreateOrUpdateComment comment, String username);

    /**
     * Обновление комментария с проверкой прав доступа.
     * Доступно только автору комментария или пользователю с ролью ADMIN.
     * @param adId ID объявления
     * @param commentId ID комментария
     * @param comment обновлённый текст
     * @param username имя пользователя
     * @return Optional с обновлённым комментарием
     */
    Optional<Comment> updateComment(Integer adId, Integer commentId, CreateOrUpdateComment comment, String username);

    /**
     * Удаление комментария с проверкой прав доступа.
     * Доступно только автору комментария или пользователю с ролью ADMIN.
     * @param adId ID объявления
     * @param commentId ID комментария
     * @param username имя пользователя
     */
    void deleteComment(Integer adId, Integer commentId, String username);
}
