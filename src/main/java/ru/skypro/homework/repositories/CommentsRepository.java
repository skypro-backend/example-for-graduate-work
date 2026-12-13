package ru.skypro.homework.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.CommentsEntity;

import java.util.List;

public interface CommentsRepository extends JpaRepository<CommentsEntity, Integer> {

    List<CommentsEntity> findAllByAdPkOrderByCreatedAtDesc(Integer adPk);
}