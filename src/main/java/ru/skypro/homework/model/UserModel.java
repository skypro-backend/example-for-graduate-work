package ru.skypro.homework.model;

import javax.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import ru.skypro.homework.dto.Role;

/**
 * JPA-сущность пользователя.
 * Соответствует таблице users в БД.
 */
@Data
@Entity
@Table(name = "users")
public class UserModel {

    /** Уникальный идентификатор пользователя */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    /** Логин пользователя (уникальный) */
    @Column(name = "username", nullable = false, unique = true)
    private String username;

    /** Зашифрованный пароль (BCrypt) */
    @Column(name = "password", nullable = false)
    private String password;

    /** Имя пользователя */
    @Column(name = "first_name")
    private String firstName;

    /** Фамилия пользователя */
    @Column(name = "last_name")
    private String lastName;

    /** Номер телефона */
    @Column(name = "phone")
    private String phone;

    /** Роль пользователя (USER или ADMIN) */
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private Role role;

    /** Имя файла аватара (путь к изображению в ФС) */
    @Column(name = "image")
    private String image;

    /** Объявления пользователя (ленивая загрузка) */
    @EqualsAndHashCode.Exclude
    @OneToMany(mappedBy = "author", fetch = FetchType.LAZY)
    private java.util.List<AdModel> ads;

    /** Комментарии пользователя (ленивая загрузка) */
    @EqualsAndHashCode.Exclude
    @OneToMany(mappedBy = "author", fetch = FetchType.LAZY)
    private java.util.List<CommentModel> comments;
}
