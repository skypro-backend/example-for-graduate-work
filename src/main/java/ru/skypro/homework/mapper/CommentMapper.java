package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.skypro.homework.dto.CommentDTO;
import ru.skypro.homework.entity.Comment;

import java.time.ZoneId;

@Mapper(componentModel = "spring")
/** MapStruct-маппер между сущностями и DTO комментариев. */
public interface CommentMapper {

    @Mapping(target = "pk", source = "id")
    @Mapping(target = "author", source = "author.id")
    @Mapping(target = "authorFirstName", source = "author.firstName")
    @Mapping(target = "authorImage", source = "author.id", qualifiedByName = "authorImage")
    @Mapping(target = "createdAt", source = "createdAt", qualifiedByName = "toEpochMilli")
    CommentDTO toDTO(Comment comment);

    @org.mapstruct.Named("authorImage")
    default String toAuthorImage(Integer authorId) {
        return authorId != null ? "/users/" + authorId + "/image" : null;
    }

    @org.mapstruct.Named("toEpochMilli")
    default Long toEpochMilli(java.time.LocalDateTime dateTime) {
        return dateTime != null
                ? dateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
                : null;
    }
}