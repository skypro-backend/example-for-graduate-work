package ru.skypro.homework.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.CommentModel;
import ru.skypro.homework.model.UserModel;

/**
 * Маппер для преобразования между CommentModel и DTO комментариев.
 * Использует MapStruct для автоматической генерации кода маппинга.
 */
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CommentMapper {

    /**
     * Преобразование CreateOrUpdateComment DTO в CommentModel.
     * Игнорирует поля: id, author, ad, createdAt.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "ad", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    CommentModel toCommentModel(CreateOrUpdateComment createOrUpdateComment, UserModel author, AdModel ad);

    /**
     * Преобразование CommentModel в Comment DTO.
     * Включает информацию об авторе.
     */
    @Mapping(target = "pk", source = "id")
    @Mapping(target = "author", source = "author.id")
    @Mapping(target = "authorImage", source = "author.image")
    @Mapping(target = "authorFirstName", source = "author.firstName")
    Comment toCommentDTO(CommentModel entity);

    /**
     * Обновление CommentModel из CreateOrUpdateComment DTO.
     */
    void updateCommentFromDTO(@MappingTarget CommentModel entity, CreateOrUpdateComment createOrUpdateComment);
}
