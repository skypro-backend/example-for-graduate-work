package ru.skypro.homework.model;

import javax.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * JPA-сущность объявления.
 * Соответствует таблице ads в БД.
 */
@Data
@Entity
@Table(name = "ads")
public class AdModel {

    /** Уникальный идентификатор объявления */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    /** Автор объявления (ленивая загрузка) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    @EqualsAndHashCode.Exclude
    private UserModel author;

    /** Имя файла изображения (путь к изображению в ФС) */
    @Column(name = "image")
    private String image;

    /** Цена объявления */
    @Column(name = "price")
    private Integer price;

    /** Заголовок объявления */
    @Column(name = "title")
    private String title;

    /** Описание объявления */
    @Column(name = "description")
    private String description;

    /** Комментарии к объявлению (ленивая загрузка) */
    @EqualsAndHashCode.Exclude
    @OneToMany(mappedBy = "ad", fetch = FetchType.LAZY)
    private java.util.List<CommentModel> comments;
}
