package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.model.UserModel;

import java.util.Optional;

/**
 * JPA-репозиторий для работы с сущностью UserModel.
 * Предоставляет методы для поиска пользователей по имени и роли.
 */
public interface UserRepository extends JpaRepository<UserModel, Integer> {

    /**
     * Поиск пользователя по имени.
     * @param username имя пользователя
     * @return Optional с найденным пользователем
     */
    Optional<UserModel> findByUsername(String username);

    /**
     * Проверка существования пользователя по имени.
     * @param username имя пользователя
     * @return true если пользователь существует
     */
    boolean existsByUsername(String username);

    /**
     * Поиск пользователей по роли.
     * @param role роль пользователя
     * @return список пользователей с указанной ролью
     */
    java.util.List<UserModel> findByRole(Role role);
}
