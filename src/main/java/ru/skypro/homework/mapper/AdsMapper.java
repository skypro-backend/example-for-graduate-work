package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.dto.CreateOrUpdateAd;
import ru.skypro.homework.dto.ExtendedAd;
import ru.skypro.homework.entity.AdsEntity;

@Mapper(componentModel = "spring")
public interface AdsMapper {

    @Mapping(target = "author", source = "author.id") // <-- Явно указываем, что author = это ID автора
    Ad toDto(AdsEntity entity);

    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "authorLastName", source = "author.lastName")
    @Mapping(target = "email", source = "author.email")
    @Mapping(target = "phone", source = "author.phone")
    ExtendedAd toExtendedDto(AdsEntity entity);

    @Mapping(target = "pk", ignore = true)
    @Mapping(target = "author", ignore = true)
    AdsEntity toEntity(CreateOrUpdateAd dto);

    @Mapping(target = "pk", ignore = true)
    @Mapping(target = "author", ignore = true)
    void updateEntityFromDto(CreateOrUpdateAd dto, @MappingTarget AdsEntity entity);
}