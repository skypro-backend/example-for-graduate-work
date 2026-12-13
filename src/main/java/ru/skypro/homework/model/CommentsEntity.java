package ru.skypro.homework.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "comments")
@Getter
@Setter
public class CommentsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Integer pk;

    @ManyToOne(fetch = FetchType.LAZY) // тип связи(стратегия загрузки) LAZY достанет данные из базы только по запросу и только запрашиваемые, EAGER - берет сразу все.
    // все обращения к ленивым полям должны происходить внутри @Transactional методов сервиса
    @JoinColumn(name = "ad_id", nullable = false) // @JoinColumn только вместе с аннотациями связей, указывает Foreign Key
    private AdsEntity ad; //ORM. В БД будет лежать только id, а на уровне Java-кода будет использоваться сам объект

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private UsersEntity user;

    @Column(nullable = false)
    @NotNull
    private String text;

    @Column(name = "created_at", nullable = false)
    @NotNull
    private Long createdAt;

    public CommentsEntity() {
    }
}