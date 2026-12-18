package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.ImageModel;

import java.util.Optional;

/**
 * JPA-репозиторий для работы с сущностью ImageModel.
 * Используется для резервного хранения изображений в БД.
 */
public interface ImageRepository extends JpaRepository<ImageModel, String> {

    /**
     * Поиск изображения по имени файла.
     * @param filename имя файла
     * @return Optional с найденным изображением
     */
    Optional<ImageModel> findByFilename(String filename);
}
