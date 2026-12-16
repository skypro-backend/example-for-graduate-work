package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.skypro.homework.dto.UserDTO;
import ru.skypro.homework.entity.User;

@Mapper(componentModel = "spring")
/** MapStruct-маппер между сущностями и DTO пользователей. */
public interface UserMapper {

    @Mapping(target = "email", source = "username")
    @Mapping(target = "image", expression = "java(user.getId() != null ? \"/users/\" + user.getId() + \"/image\" : null)")
    UserDTO toDTO(User user);
}