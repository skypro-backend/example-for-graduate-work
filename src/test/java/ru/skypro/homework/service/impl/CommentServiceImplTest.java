package ru.skypro.homework.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.access.AccessDeniedException;
import ru.skypro.homework.constant.ErrorMessages;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.dto.Role;
import ru.skypro.homework.exception.AdNotFoundException;
import ru.skypro.homework.exception.CommentNotFoundException;
import ru.skypro.homework.exception.UserNotFoundException;
import ru.skypro.homework.mapper.CommentMapper;
import ru.skypro.homework.model.AdModel;
import ru.skypro.homework.model.CommentModel;
import ru.skypro.homework.model.UserModel;
import ru.skypro.homework.repository.AdRepository;
import ru.skypro.homework.repository.CommentRepository;
import ru.skypro.homework.repository.UserRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.doAnswer;

/**
 * Unit-тесты для CommentServiceImpl.
 * Проверяют бизнес-логику сервиса комментариев с проверкой прав доступа.
 */
@ExtendWith(MockitoExtension.class)
class CommentServiceImplTest {

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private AdRepository adRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CommentMapper commentMapper;

    private CommentServiceImpl commentService;

    private UserModel author;
    private AdModel testAd;
    private CommentModel testComment;

    @BeforeEach
    void setUp() {
        commentService = new CommentServiceImpl(commentRepository, adRepository, userRepository, commentMapper);

        author = new UserModel();
        author.setId(1);
        author.setUsername("comment_author");
        author.setRole(Role.USER);

        testAd = new AdModel();
        testAd.setId(1);
        testAd.setTitle("Test Ad");

        testComment = new CommentModel();
        testComment.setId(1);
        testComment.setText("Test comment");
        testComment.setAuthor(author);
        testComment.setAd(testAd);
        testComment.setCreatedAt(System.currentTimeMillis());
    }

    @Test
    void getComments_shouldReturnCommentsWhenExist() {
        // Подготовка
        Comments expectedComments = new Comments();
        expectedComments.setCount(1);

        when(commentRepository.findByAdId(1)).thenReturn(List.of(testComment));
        when(commentRepository.countByAdId(1)).thenReturn(1L);
        when(commentMapper.toCommentDTO(testComment)).thenReturn(new Comment());

        // Выполнение
        Comments result = commentService.getComments(1);

        // Проверка
        assertNotNull(result);
        assertEquals(1, result.getCount());
    }

    @Test
    void getComments_shouldReturnEmptyWhenNoComments() {
        // Подготовка
        when(commentRepository.findByAdId(1)).thenReturn(List.of());
        when(commentRepository.countByAdId(1)).thenReturn(0L);

        // Выполнение
        Comments result = commentService.getComments(1);

        // Проверка
        assertNotNull(result);
        assertEquals(0, result.getCount());
    }

    @Test
    void addComment_shouldCreateCommentWhenAllExist() {
        // Подготовка
        CreateOrUpdateComment createDto = new CreateOrUpdateComment();
        createDto.setText("New comment text");

        CommentModel savedComment = new CommentModel();
        savedComment.setId(10);
        savedComment.setText("New comment text");

        when(userRepository.findByUsername("comment_author")).thenReturn(Optional.of(author));
        when(adRepository.findById(1)).thenReturn(Optional.of(testAd));
        when(commentMapper.toCommentModel(any(CreateOrUpdateComment.class), any(UserModel.class), any(AdModel.class))).thenReturn(savedComment);
        when(commentRepository.save(any(CommentModel.class))).thenReturn(savedComment);
        when(commentMapper.toCommentDTO(savedComment)).thenReturn(new Comment());

        // Выполнение
        Comment result = commentService.addComment(1, createDto, "comment_author");

        // Проверка
        assertNotNull(result);
        verify(commentRepository).save(any(CommentModel.class));
    }

    @Test
    void addComment_shouldThrowWhenUserNotFound() {
        // Подготовка
        CreateOrUpdateComment createDto = new CreateOrUpdateComment();
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        // Выполнение и проверка
        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> commentService.addComment(1, createDto, "unknown")
        );
        assertEquals(ErrorMessages.USER_NOT_FOUND, exception.getMessage());
    }

    @Test
    void addComment_shouldThrowWhenAdNotFound() {
        // Подготовка
        CreateOrUpdateComment createDto = new CreateOrUpdateComment();
        when(userRepository.findByUsername("comment_author")).thenReturn(Optional.of(author));
        when(adRepository.findById(999)).thenReturn(Optional.empty());

        // Выполнение и проверка
        AdNotFoundException exception = assertThrows(
                AdNotFoundException.class,
                () -> commentService.addComment(999, createDto, "comment_author")
        );
        assertEquals(ErrorMessages.AD_NOT_FOUND, exception.getMessage());
    }

    @Test
    void updateComment_shouldUpdateWhenUserIsAuthor() {
        // Подготовка
        CreateOrUpdateComment updateDto = new CreateOrUpdateComment();
        updateDto.setText("Updated comment");

        when(commentRepository.findById(1)).thenReturn(Optional.of(testComment));
        doAnswer(invocation -> {
            CommentModel comment = invocation.getArgument(0);
            comment.setText("Updated comment");
            return null;
        }).when(commentMapper).updateCommentFromDTO(any(CommentModel.class), any(CreateOrUpdateComment.class));
        when(commentRepository.save(any(CommentModel.class))).thenReturn(testComment);
        when(commentMapper.toCommentDTO(any(CommentModel.class))).thenReturn(new Comment());

        // Выполнение
        Optional<Comment> result = commentService.updateComment(1, 1, updateDto, "comment_author");

        // Проверка
        assertTrue(result.isPresent());
        verify(commentRepository).save(any(CommentModel.class));
    }

    @Test
    void updateComment_shouldReturnEmptyWhenCommentNotFound() {
        // Подготовка
        CreateOrUpdateComment updateDto = new CreateOrUpdateComment();
        when(commentRepository.findById(999)).thenReturn(Optional.empty());

        // Выполнение
        Optional<Comment> result = commentService.updateComment(1, 999, updateDto, "author");

        // Проверка
        assertTrue(result.isEmpty());
    }

    @Test
    void updateComment_shouldReturnEmptyWhenAdIdMismatch() {
        // Подготовка
        CreateOrUpdateComment updateDto = new CreateOrUpdateComment();
        CommentModel wrongAdComment = new CommentModel();
        wrongAdComment.setId(1);
        wrongAdComment.setAd(new AdModel());
        wrongAdComment.getAd().setId(999);
        wrongAdComment.setAuthor(author);

        when(commentRepository.findById(1)).thenReturn(Optional.of(wrongAdComment));

        // Выполнение
        Optional<Comment> result = commentService.updateComment(1, 1, updateDto, "comment_author");

        // Проверка
        assertTrue(result.isEmpty());
    }

    @Test
    void deleteComment_shouldDeleteWhenUserIsAuthor() {
        // Подготовка
        when(commentRepository.findById(1)).thenReturn(Optional.of(testComment));

        // Выполнение
        commentService.deleteComment(1, 1, "comment_author");

        // Проверка
        verify(commentRepository).delete(testComment);
    }

    @Test
    void deleteComment_shouldThrowWhenCommentNotFound() {
        // Подготовка
        when(commentRepository.findById(999)).thenReturn(Optional.empty());

        // Выполнение и проверка
        CommentNotFoundException exception = assertThrows(
                CommentNotFoundException.class,
                () -> commentService.deleteComment(1, 999, "author")
        );
        assertEquals(ErrorMessages.COMMENT_NOT_FOUND, exception.getMessage());
    }

    @Test
    void deleteComment_shouldThrowWhenCommentBelongsToDifferentAd() {
        // Подготовка
        CommentModel wrongAdComment = new CommentModel();
        wrongAdComment.setId(1);
        wrongAdComment.setAd(new AdModel());
        wrongAdComment.getAd().setId(999);
        wrongAdComment.setAuthor(author);

        when(commentRepository.findById(1)).thenReturn(Optional.of(wrongAdComment));

        // Выполнение и проверка
        CommentNotFoundException exception = assertThrows(
                CommentNotFoundException.class,
                () -> commentService.deleteComment(1, 1, "comment_author")
        );
        assertEquals(ErrorMessages.COMMENT_NOT_BELONG_TO_AD, exception.getMessage());
    }

    @Test
    void deleteComment_shouldThrowAccessDeniedWhenUserIsNotAuthor() {
        // Подготовка
        UserModel otherUser = createUser("other_user", Role.USER);
        CommentModel otherComment = new CommentModel();
        otherComment.setId(1);
        otherComment.setAd(testAd);
        otherComment.setAuthor(otherUser);

        when(commentRepository.findById(1)).thenReturn(Optional.of(otherComment));

        // Выполнение и проверка
        assertThrows(
                AccessDeniedException.class,
                () -> commentService.deleteComment(1, 1, "comment_author")
        );
        verify(commentRepository, never()).delete(any());
    }

    @Test
    void deleteComment_shouldAllowAdminToDelete() {
        // Подготовка
        UserModel admin = createUser("admin", Role.ADMIN);
        CommentModel otherComment = new CommentModel();
        otherComment.setId(1);
        otherComment.setAd(testAd);
        otherComment.setAuthor(author);

        when(commentRepository.findById(1)).thenReturn(Optional.of(otherComment));
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(admin));

        // Выполнение
        commentService.deleteComment(1, 1, "admin");

        // Проверка
        verify(commentRepository).delete(otherComment);
    }

    private UserModel createUser(String username, Role role) {
        UserModel user = new UserModel();
        user.setUsername(username);
        user.setRole(role);
        return user;
    }
}
