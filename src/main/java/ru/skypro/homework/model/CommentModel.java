package ru.skypro.homework.model;

import javax.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * JPA-сущность комментария.
 * Соответствует таблице comments в БД.
 */
@Data
@Entity
@Table(name = "comments")
public class CommentModel {

    /** Уникальный идентификатор комментария */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    /** Автор комментария (ленивая загрузка) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    @EqualsAndHashCode.Exclude
    private UserModel author;

    /** Объявление, к которому относится комментарий (ленивая загрузка) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ad_id", nullable = false)
    @EqualsAndHashCode.Exclude
    private AdModel ad;

    /** Текст комментария */
    @Column(name = "text")
    private String text;

    /** Время создания (timestamp) */
    @Column(name = "created_at")
    private Long createdAt;
}
