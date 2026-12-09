package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.entity.CommentEntity;
import java.util.List;

/**
 * Репозиторий для работы с сущностью {@link CommentEntity}.
 * Предоставляет методы поиска и сохранения объявлений в базе данных.
 */
public interface CommentRepository extends JpaRepository<CommentEntity, Integer> {
    List<CommentEntity> findAllByAdPk(Integer adId);
}