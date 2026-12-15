package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.skypro.homework.dto.Register;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.entity.UserEntity;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
/**
 * Маппер для преобразования между сущностями {@link AdEntity} и DTO {@link Ad} / {@link ExtendedAd}.
 * Использует библиотеку MapStruct.
 */
public interface UserMapper {

    User toDto(UserEntity entity);

    UpdateUser toUpdateDto(UserEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "image", ignore = true)
    @Mapping(target = "ads", ignore = true)
    @Mapping(target = "comments", ignore = true)
    @Mapping(target = "email", source = "username") // В Register поле называется username, а в Entity - email
    UserEntity toEntity(Register register);
}