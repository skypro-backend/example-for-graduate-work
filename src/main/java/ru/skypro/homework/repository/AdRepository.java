package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.UserModel;

import java.util.List;

/**
 * JPA-репозиторий для работы с сущностью AdModel.
 * Предоставляет методы для поиска объявлений по автору.
 */
public interface AdRepository extends JpaRepository<AdModel, Integer> {

    /**
     * Поиск объявлений по объекту автора.
     * @param author объект UserModel
     * @return список объявлений автора
     */
    List<AdModel> findByAuthor(UserModel author);

    /**
     * Поиск объявлений по ID автора.
     * @param authorId ID пользователя
     * @return список объявлений автора
     */
    List<AdModel> findByAuthorId(Integer authorId);
}
