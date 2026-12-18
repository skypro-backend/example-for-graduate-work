package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.CommentModel;
import ru.skypro.homework.model.UserModel;

import java.util.List;

/**
 * JPA-репозиторий для работы с сущностью CommentModel.
 * Предоставляет методы для поиска комментариев по объявлению, автору и подсчёта.
 */
public interface CommentRepository extends JpaRepository<CommentModel, Integer> {

    /**
     * Поиск комментариев по объекту объявления.
     * @param ad объект AdModel
     * @return список комментариев к объявлению
     */
    List<CommentModel> findByAd(AdModel ad);

    /**
     * Поиск комментариев по ID объявления.
     * @param adId ID объявления
     * @return список комментариев к объявлению
     */
    List<CommentModel> findByAdId(Integer adId);

    /**
     * Поиск комментариев по объекту автора.
     * @param author объект UserModel
     * @return список комментариев автора
     */
    List<CommentModel> findByAuthor(UserModel author);

    /**
     * Подсчёт количества комментариев к объявлению.
     * @param adId ID объявления
     * @return количество комментариев
     */
    long countByAdId(Integer adId);
}
