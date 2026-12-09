package ru.skypro.homework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.CommentModel;
import ru.skypro.homework.model.UserModel;

import java.util.List;

public interface CommentRepository extends JpaRepository<CommentModel, Integer> {

    List<CommentModel> findByAd(AdModel ad);

    List<CommentModel> findByAdId(Integer adId);

    List<CommentModel> findByAuthor(UserModel author);

    long countByAdId(Integer adId);
}
