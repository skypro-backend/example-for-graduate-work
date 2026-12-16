package ru.skypro.homework.service;

import ru.skypro.homework.dto.CommentDTO;
import ru.skypro.homework.dto.CommentsDTO;
import ru.skypro.homework.dto.CreateOrUpdateCommentDTO;
/** Сервис работы с комментариями. */
public interface CommentService {
    /**
     * Возвращает список комментариев объявления.
     *
     * @param adId идентификатор объявления
     * @return DTO списка комментариев с количеством
     * @throws ru.skypro.homework.exception.NotFoundException если объявление не найдено
     */
    CommentsDTO getComments(Integer adId);

    /**
     * Добавляет комментарий к объявлению от имени пользователя.
     *
     * @param adId     идентификатор объявления
     * @param comment  DTO с текстом комментария
     * @param username логин автора комментария
     * @return созданный комментарий
     */
    CommentDTO addComment(Integer adId, CreateOrUpdateCommentDTO comment, String username);

    /**
     * Обновляет текст комментария. Разрешено только автору или администратору.
     *
     * @param adId      идентификатор объявления
     * @param commentId идентификатор комментария
     * @param comment   новые данные
     * @param username  логин текущего пользователя
     * @param isAdmin   флаг роли ADMIN
     * @return обновлённый комментарий
     */
    CommentDTO updateComment(Integer adId, Integer commentId, CreateOrUpdateCommentDTO comment, String username, boolean isAdmin);

    /**
     * Удаляет комментарий. Разрешено только автору или администратору.
     *
     * @param adId      идентификатор объявления
     * @param commentId идентификатор комментария
     * @param username  логин текущего пользователя
     * @param isAdmin   флаг роли ADMIN
     */
    void deleteComment(Integer adId, Integer commentId, String username, boolean isAdmin);
}