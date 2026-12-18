package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.service.CommentService;

import javax.validation.Valid;
import java.security.Principal;
import java.util.Optional;

/**
 * Контроллер управления комментариями к объявлениям.
 * Предоставляет CRUD-операции для комментариев с проверкой прав доступа.
 */
@CrossOrigin(value = "http://localhost:3000")
@RestController
@RequiredArgsConstructor
@RequestMapping("/ads")
public class CommentController {

    /** Сервис управления комментариями */
    private final CommentService commentService;

    /**
     * Получение комментариев к объявлению.
     * @param id ID объявления
     * @return список комментариев к объявлению
     */
    @Operation(summary = "Получение комментариев объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список комментариев",
                    content = @Content(schema = @Schema(implementation = Comments.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено", content = @Content)
    })
    @GetMapping("/{id}/comments")
    public ResponseEntity<Comments> getComments(@Parameter(description = "id объявления") @PathVariable Integer id) {
        return ResponseEntity.ok(commentService.getComments(id));
    }

    /**
     * Добавление комментария к объявлению.
     * @param id ID объявления
     * @param comment текст комментария
     * @param principal текущий авторизованный пользователь
     * @return созданный комментарий
     */
    @Operation(summary = "Добавление комментария к объявлению")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий создан",
                    content = @Content(schema = @Schema(implementation = Comment.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено", content = @Content)
    })
    @PostMapping("/{id}/comments")
    public ResponseEntity<Comment> addComment(@Parameter(description = "id объявления") @PathVariable Integer id,
                                               @RequestBody @Valid CreateOrUpdateComment comment,
                                               @Parameter(hidden = true) Principal principal) {
        return ResponseEntity.ok(commentService.addComment(id, comment, principal.getName()));
    }

    /**
     * Обновление комментария.
     * Доступно только автору комментария или пользователю с ролью ADMIN.
     * @param adId ID объявления
     * @param commentId ID комментария
     * @param comment обновлённый текст
     * @param principal текущий авторизованный пользователь
     * @return обновлённый комментарий или 404
     */
    @Operation(summary = "Обновление комментария")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий обновлён",
                    content = @Content(schema = @Schema(implementation = Comment.class))),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён", content = @Content),
            @ApiResponse(responseCode = "404", description = "Комментарий не найден", content = @Content)
    })
    @PatchMapping("/{adId}/comments/{commentId}")
    public ResponseEntity<Comment> updateComment(@Parameter(description = "id объявления") @PathVariable Integer adId,
                                                  @Parameter(description = "id комментария") @PathVariable Integer commentId,
                                                  @RequestBody @Valid CreateOrUpdateComment comment,
                                                  @Parameter(hidden = true) Principal principal) {
        Optional<Comment> result = commentService.updateComment(adId, commentId, comment, principal.getName());
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /**
     * Удаление комментария.
     * Доступно только автору комментария или пользователю с ролью ADMIN.
     * @param adId ID объявления
     * @param commentId ID комментария
     * @param principal текущий авторизованный пользователь
     */
    @Operation(summary = "Удаление комментария")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Комментарий удалён"),
            @ApiResponse(responseCode = "401", description = "Неавторизованный пользователь", content = @Content),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён", content = @Content),
            @ApiResponse(responseCode = "404", description = "Комментарий не найден", content = @Content)
    })
    @DeleteMapping("/{adId}/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(@Parameter(description = "id объявления") @PathVariable Integer adId,
                                               @Parameter(description = "id комментария") @PathVariable Integer commentId,
                                               @Parameter(hidden = true) Principal principal) {
        commentService.deleteComment(adId, commentId, principal.getName());
        return ResponseEntity.noContent().build();
    }
}
