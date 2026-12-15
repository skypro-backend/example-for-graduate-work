package ru.skypro.homework.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ads")
@Getter
@Setter
public class AdsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Integer pk;

    @Column(name = "author_id", nullable = false)
    @NotNull
    private Integer authorId;

    @Column(nullable = false)
    @NotNull
    private String title;

    @Column(nullable = false)
    @NotNull
    private Integer price;

    private String description;

    private String image;

    public AdsEntity() {
    }
}
