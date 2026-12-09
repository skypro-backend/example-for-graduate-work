package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.entity.AdEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
/**
 * Маппер для преобразования между сущностями {@link AdEntity} и DTO {@link Ad} / {@link ExtendedAd}.
 * Использует библиотеку MapStruct.
 */
public interface AdMapper {

    @Mapping(target = "image", expression = "java(entity.getImage() != null ? \"/ads/\" + entity.getPk() + \"/image\" : null)")
    @Mapping(target = "author", source = "author.id")
    Ad toDto(AdEntity entity);

    @Mapping(target = "image", expression = "java(entity.getImage() != null ? \"/ads/\" + entity.getPk() + \"/image\" : null)")
    @Mapping(target = "pk", source = "pk")
    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "authorLastName", source = "author.lastName")
    @Mapping(target = "email", source = "author.email")
    @Mapping(target = "phone", source = "author.phone")
    ExtendedAd toExtendedDto(AdEntity entity);

    @Mapping(target = "pk", ignore = true)
    @Mapping(target = "image", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "comments", ignore = true)
    AdEntity toEntity(CreateOrUpdateAd dto);
}