package ru.skypro.homework.entity;

import lombok.Data;
import javax.persistence.*;
/**
 * Сущность объявления для таблицы ads.
 * Хранит заголовок, цену, описание, картинку и ссылку на автора.
 */
@Data
@Entity
@Table(name = "ads")
public class AdsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pk;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer price;

    private String description;
    private String image;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private UserEntity author;
}