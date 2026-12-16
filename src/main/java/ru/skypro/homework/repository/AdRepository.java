package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.skypro.homework.entity.Ad;

import java.util.List;

@Repository
/** Spring Data репозиторий объявлений. */
public interface AdRepository extends JpaRepository<Ad, Integer> {
    List<Ad> findByAuthorId(Integer authorId);
}