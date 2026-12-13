package ru.skypro.homework.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.skypro.homework.dto.CommentDTO;
import ru.skypro.homework.dto.CommentsDTO;
import ru.skypro.homework.dto.CreateOrUpdateCommentDTO;

import javax.validation.Valid;
import java.util.Collections;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ads/{adId}/comments")
@Tag(name = "Комментарии", description = "API для работы с комментариями")
public class CommentController {

    // private final CommentService commentService;  // раскомментируем на Этапе III

    @Operation(summary = "Получение комментариев объявления")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено")
    })
    @GetMapping
    public ResponseEntity<CommentsDTO> getComments(
            @Parameter(description = "ID объявления") @PathVariable Integer adId) {
        // TODO: реализовать на Этапе III
        return ResponseEntity.ok(new CommentsDTO(0, Collections.emptyList()));
    }

    @Operation(summary = "Добавление комментария к объявлению")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий создан"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "404", description = "Объявление не найдено")
    })
    @PostMapping
    public ResponseEntity<CommentDTO> addComment(
            @Parameter(description = "ID объявления") @PathVariable Integer adId,
            @Valid @RequestBody CreateOrUpdateCommentDTO comment) {
        // TODO: реализовать на Этапе III
        // Возвращаем DTO с ID (pk) созданного комментария
        CommentDTO response = CommentDTO.builder()
                .pk(1)  // заглушка, потом будет реальный ID
                .author(1)
                .authorImage("/users/1/image")
                .authorFirstName("Иван")
                .createdAt(System.currentTimeMillis())
                .text(comment.getText())
                .build();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Удаление комментария")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Комментарий удалён"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Комментарий не найден")
    })
    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @Parameter(description = "ID объявления") @PathVariable Integer adId,
            @Parameter(description = "ID комментария") @PathVariable Integer commentId) {
        // TODO: реализовать на Этапе III
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Обновление комментария")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Комментарий не найден")
    })
    @PatchMapping("/{commentId}")
    public ResponseEntity<CommentDTO> updateComment(
            @Parameter(description = "ID объявления") @PathVariable Integer adId,
            @Parameter(description = "ID комментария") @PathVariable Integer commentId,
            @Valid @RequestBody CreateOrUpdateCommentDTO comment) {
        // TODO: реализовать на Этапе III
        // Возвращаем обновлённый DTO
        CommentDTO response = CommentDTO.builder()
                .pk(commentId)
                .author(1)
                .authorImage("/users/1/image")
                .authorFirstName("Иван")
                .createdAt(System.currentTimeMillis())
                .text(comment.getText())
                .build();
        return ResponseEntity.ok(response);
    }
}