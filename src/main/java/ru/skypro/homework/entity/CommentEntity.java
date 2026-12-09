package ru.skypro.homework.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Data
/**
 * Сущность, представляющая таблицу [название таблицы] в базе данных.
 * [Одна строка: что она хранит, например: "Хранит информацию о зарегистрированных пользователях"].
 */
public class CommentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pk;

    @Column(nullable = false)
    private String text;

    @Column(nullable = false)
    private Long createdAt; // Время в миллисекундах, как в DTO

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private UserEntity author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ad_id", nullable = false)
    private AdEntity ad;
}