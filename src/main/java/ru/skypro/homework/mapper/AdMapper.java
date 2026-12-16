package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.skypro.homework.dto.AdDTO;
import ru.skypro.homework.dto.ExtendedAdDTO;
import ru.skypro.homework.entity.Ad;

@Mapper(componentModel = "spring")
/** MapStruct-маппер между сущностями и DTO объявлений. */
public interface AdMapper {

    @Mapping(target = "pk", source = "id")
    @Mapping(target = "author", source = "author.id")
    @Mapping(target = "image", expression = "java(ad.getId() != null ? \"/ads/\" + ad.getId() + \"/image\" : null)")
    AdDTO toDTO(Ad ad);

    @Mapping(target = "pk", source = "id")
    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "authorLastName", source = "author.lastName")
    @Mapping(target = "email", source = "author.username")
    @Mapping(target = "phone", source = "author.phone")
    @Mapping(target = "image", expression = "java(ad.getId() != null ? \"/ads/\" + ad.getId() + \"/image\" : null)")
    ExtendedAdDTO toExtendedDTO(Ad ad);
}