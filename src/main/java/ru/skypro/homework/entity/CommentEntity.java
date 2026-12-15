
package ru.skypro.homework.entity;

import lombok.Data;
import javax.persistence.*;
/**
 * Сущность комментария для таблицы comments.
 * Хранит текст, дату создания, ссылку на автора и на объявление.
 */
@Data
@Entity
@Table(name = "comments")
public class CommentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pk;

    @Column(nullable = false)
    private String text;

    @Column(nullable = false)
    private Long createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private UserEntity author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ads_pk")
    private AdsEntity ads;
}