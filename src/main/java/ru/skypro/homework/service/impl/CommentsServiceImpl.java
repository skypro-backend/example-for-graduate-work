package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.model.CommentsEntity;
import ru.skypro.homework.model.UsersEntity;
import ru.skypro.homework.repositories.AdsRepository;
import ru.skypro.homework.repositories.CommentsRepository;
import ru.skypro.homework.service.CommentsService;
import ru.skypro.homework.service.PermissionService;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommentsServiceImpl implements CommentsService {

    private final CommentsRepository commentsRepository;
    private final AdsRepository adsRepository;
    private final PermissionService permissionService;

    @Override
    @Transactional(readOnly = true)
    public Comments getComments(Integer id) {
        if (!adsRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Объявление не найдено");
        }

        List<CommentsEntity> entities = commentsRepository.findAllByAdPkOrderByCreatedAtDesc(id);

        Comments comments = new Comments();
        comments.setCount(entities.size());
        comments.setResults(entities.stream()
                .map(this::mapToCommentDto)
                .collect(Collectors.toList()));

        return comments;
    }

    @Override
    @Transactional
    public Comment addComment(Integer adId, CreateOrUpdateComment dto) {
        if (!adsRepository.existsById(adId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Объявление не найдено");
        }

        UsersEntity user = permissionService.getCurrentUser();

        CommentsEntity commentEntity = new CommentsEntity();
        commentEntity.setAd(adsRepository.getReferenceById(adId));
        commentEntity.setUser(user);
        commentEntity.setText(dto.getText());
        commentEntity.setCreatedAt(System.currentTimeMillis());

        commentsRepository.save(commentEntity);

        return mapToCommentDto(commentEntity);
    }

    @Override
    @Transactional
    public Comment updateComment(Integer adId, Integer commentId, CreateOrUpdateComment dto) {
        CommentsEntity commentEntity = commentsRepository.findById(commentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Комментарий не найден"));

        permissionService.checkCommentAccess(commentEntity);

        commentEntity.setText(dto.getText());
        commentsRepository.saveAndFlush(commentEntity);

        return mapToCommentDto(commentEntity);
    }

    @Override
    @Transactional
    public void deleteComment(Integer adId, Integer commentId) {
        CommentsEntity commentEntity = commentsRepository.findById(commentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Комментарий не найден"));

        permissionService.checkCommentAccess(commentEntity);

        commentsRepository.deleteById(commentId);
    }

    private Comment mapToCommentDto(CommentsEntity entity) {
        Comment dto = new Comment();
        dto.setPk(entity.getPk());
        dto.setText(entity.getText());
        dto.setCreatedAt(entity.getCreatedAt());

        UsersEntity author = entity.getUser();
        dto.setAuthor(author.getId());
        dto.setAuthorFirstName(author.getFirstName());
        dto.setAuthorImage(author.getImage());

        return dto;
    }
}