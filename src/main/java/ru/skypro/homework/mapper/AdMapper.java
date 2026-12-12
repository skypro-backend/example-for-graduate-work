package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.skypro.homework.dto.Ad;
import ru.skypro.homework.model.AdEntity;

@Mapper(componentModel = "spring")
public interface AdMapper {

    @Mapping(source = "id", target = "pk", qualifiedByName = "longToInt")
    @Mapping(source = "author.id", target = "author", qualifiedByName = "longToInt")
    Ad toDto(AdEntity entity);

    @Mapping(source = "pk", target = "id", qualifiedByName = "intToLong")
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "description", ignore = true)
    @Mapping(target = "comments", ignore = true)
    AdEntity toEntity(Ad dto);

    @Named("longToInt")
    default Integer longToInt(Long value) {
        return value == null ? null : value.intValue();
    }

    @Named("intToLong")
    default Long intToLong(Integer value) {
        return value == null ? null : value.longValue();
    }
}