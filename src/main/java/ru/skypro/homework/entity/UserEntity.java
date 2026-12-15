package ru.skypro.homework.entity;

import lombok.Data;
import ru.skypro.homework.dto.Role;
import javax.persistence.*;
import java.util.List;
/**
 * Сущность пользователя для таблицы users.
 * Хранит email, пароль, имя, фамилию, телефон, роль, аватар и связи с объявлениями и комментариями.
 */
@Data
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String firstName;
    private String lastName;
    private String phone;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String image;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<AdsEntity> ads;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<CommentEntity> comments;
}