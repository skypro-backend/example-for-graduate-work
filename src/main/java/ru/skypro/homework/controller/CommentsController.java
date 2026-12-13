package ru.skypro.homework.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.jspecify.annotations.Nullable;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.service.CommentsService;

@Slf4j
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
public class CommentsController {

    private final CommentsService commentsService;

    @GetMapping("/ads/{id}/comments")
    public ResponseEntity<Comments> getComments(@PathVariable("id") Integer id) {
        log.info("Получение комментариев объявления");
        return ResponseEntity.ok().body(commentsService.getComments(id));
    }

    @PostMapping("/ads/{id}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable("id") Integer id, @RequestBody @Valid CreateOrUpdateComment createOrUpdateComment) {
        log.info("Добавление комментария к объявлению");
        return ResponseEntity.ok().body(commentsService.addComment(id,createOrUpdateComment));
    }

    @PatchMapping("/ads/{adId}/comments/{commentId}")
    public ResponseEntity<Comment> updateComment(@PathVariable("adId") Integer adId, @PathVariable("commentId") Integer commentId, @RequestBody @Valid CreateOrUpdateComment createOrUpdateComment) {
        log.info("Обновление комментария");
        return ResponseEntity.ok().body(commentsService.updateComment(adId,commentId,createOrUpdateComment));
    }

    @DeleteMapping("/ads/{adId}/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@PathVariable("adId") Integer adId, @PathVariable("commentId") Integer commentId) {
        log.info("Удаление комментария");
       commentsService.deleteComment(adId,commentId);
        return ResponseEntity.ok().build();
    }

}
