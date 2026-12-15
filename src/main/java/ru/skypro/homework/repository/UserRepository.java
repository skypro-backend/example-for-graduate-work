package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.entity.UserEntity;
import java.util.Optional;

/**
 * Репозиторий для работы с сущностью {@link UserEntity}.
 * Предоставляет методы поиска и сохранения объявлений в базе данных.
 */
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByEmail(String email);
    boolean existsByEmail(String email);
}