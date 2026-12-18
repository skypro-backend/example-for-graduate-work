package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.util.ImageUtils;

/**
 * Маппер для преобразования между AdModel и DTO объявлений.
 * Использует MapStruct для автоматической генерации кода маппинга.
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AdMapper {

    /**
     * Преобразование CreateOrUpdateAd DTO в AdModel.
     * Игнорирует поля: id, author, image, comments.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "image", ignore = true)
    @Mapping(target = "comments", ignore = true)
    AdModel toAdEntity(CreateOrUpdateAd createOrUpdateAd, UserModel author);

    /**
     * Преобразование AdModel в Ad DTO.
     * Преобразует id в pk, author.id в author, filename в URL.
     */
    @Mapping(target = "pk", source = "id")
    @Mapping(target = "author", source = "author.id")
    @Mapping(target = "image", source = "image", qualifiedByName = "imageToUrl")
    Ad toAdDTO(AdModel entity);

    /**
     * Преобразование AdModel в ExtendedAd DTO.
     * Включает расширенную информацию об авторе.
     */
    @Mapping(target = "pk", source = "id")
    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "authorLastName", source = "author.lastName")
    @Mapping(target = "email", source = "author.username")
    @Mapping(target = "phone", source = "author.phone")
    @Mapping(target = "image", source = "image", qualifiedByName = "imageToUrl")
    ExtendedAd toExtendedAdDTO(AdModel entity);

    /**
     * Обновление AdModel из CreateOrUpdateAd DTO.
     */
    void updateAdFromDTO(@MappingTarget AdModel entity, CreateOrUpdateAd createOrUpdateAd);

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
