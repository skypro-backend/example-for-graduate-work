package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.util.ImageUtils;

/**
 * Маппер для преобразования между UserModel и DTO пользователя.
 * Использует MapStruct для автоматической генерации кода маппинга.
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    /**
     * Преобразование Register DTO в UserModel.
     * Игнорирует поля: id, password, role, image, ads, comments.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "image", ignore = true)
    @Mapping(target = "ads", ignore = true)
    @Mapping(target = "comments", ignore = true)
    UserModel toUserModel(Register register);

    /**
     * Преобразование UserModel в User DTO.
     * Преобразует username в email и filename изображения в URL.
     */
    @Mapping(target = "email", source = "username")
    @Mapping(target = "image", source = "image", qualifiedByName = "imageToUrl")
    User toUserDTO(UserModel user);

    /**
     * Обновление UserModel из UpdateUser DTO.
     */
    void updateUserFromDTO(@MappingTarget UserModel user, UpdateUser updateUser);

    /**
     * Преобразование имени файла изображения в URL-путь.
     */
    @Named("imageToUrl")
    default String imageToUrl(String filename) {
        if (filename == null) {
            return null;
        }
        return ImageUtils.imageUrl(filename);
    }
}
