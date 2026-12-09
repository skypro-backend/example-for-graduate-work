package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.ImageModel;

import java.util.Optional;

public interface ImageRepository extends JpaRepository<ImageModel, String> {

    Optional<ImageModel> findByFilename(String filename);
}
