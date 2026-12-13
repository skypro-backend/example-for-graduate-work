package ru.skypro.homework.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.AdsEntity;

import java.util.List;

public interface AdsRepository extends JpaRepository<AdsEntity, Integer> {

    List<AdsEntity> findAllByAuthorId(Integer authorId);
}
