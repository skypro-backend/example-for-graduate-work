package ru.skypro.homework.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import ru.skypro.homework.dto.Role;

@Entity
@Table(name = "users")
@Getter
@Setter
public class UsersEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE) // занесет поле в исключение для сет генераций
    private Integer id;

    @Column(nullable = false, unique = true)
    @NotNull
    private String email;

    @Column(nullable = false)
    @NotNull
    private String password;

    @Column(name = "first_name",nullable = false)
    @NotNull
    private String firstName;

    @Column(name = "last_name",nullable = false)
    @NotNull
    private String lastName;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING) // по умолчанию сохраняется порядковый номер выбранного в enum значения, сохранение STRING добавит надежности
    @NotNull
    private Role role;

    @Nullable
    private String image;

    public UsersEntity() {
    }
}
