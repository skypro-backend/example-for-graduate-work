package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.UserModel;

import java.util.List;

public interface AdRepository extends JpaRepository<AdModel, Integer> {

    List<AdModel> findByAuthor(UserModel author);

    List<AdModel> findByAuthorId(Integer authorId);
}
