package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.model.CommentEntity;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    @Mapping(source = "id", target = "pk", qualifiedByName = "longToInt")
    @Mapping(source = "author.id", target = "author", qualifiedByName = "longToInt")
    @Mapping(source = "author.image", target = "authorImage")
    @Mapping(source = "author.firstName", target = "authorFirstName")
    @Mapping(source = "createdAt", target = "createdAt", qualifiedByName = "localDateTimeToLong")
    Comment toDto(CommentEntity entity);

    @Mapping(source = "pk", target = "id", qualifiedByName = "intToLong")
    @Mapping(source = "createdAt", target = "createdAt", qualifiedByName = "longToLocalDateTime")
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "ad", ignore = true)
    CommentEntity toEntity(Comment dto);

    @Named("longToInt")
    default Integer longToInt(Long value) {
        return value == null ? null : value.intValue();
    }

    @Named("intToLong")
    default Long intToLong(Integer value) {
        return value == null ? null : value.longValue();
    }

    @Named("localDateTimeToLong")
    default Long localDateTimeToLong(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    @Named("longToLocalDateTime")
    default LocalDateTime longToLocalDateTime(Long timestamp) {
        return timestamp == null ? null : LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(timestamp), ZoneOffset.UTC);
    }
}