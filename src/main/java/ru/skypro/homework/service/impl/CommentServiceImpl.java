package ru.skypro.homework.service.impl;

import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.service.CommentService;

import java.util.Collections;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService {

    private static final Comments EMPTY_COMMENTS = createEmptyComments();

    private static Comments createEmptyComments() {
        Comments comments = new Comments();
        comments.setCount(0);
        comments.setResults(Collections.emptyList());
        return comments;
    }

    @Override
    public Comments getComments(Integer adId) {
        return EMPTY_COMMENTS;
    }

    @Override
    public Comment addComment(Integer adId, CreateOrUpdateComment comment, String username) {
        Comment c = new Comment();
        c.setPk(0);
        c.setAuthor(0);
        c.setText("");
        c.setAuthorFirstName("");
        c.setAuthorImage("");
        c.setCreatedAt(0L);
        return c;
    }

    @Override
    public Optional<Comment> updateComment(Integer adId, Integer commentId, CreateOrUpdateComment comment, String username) {
        Comment c = new Comment();
        c.setPk(commentId);
        c.setAuthor(0);
        c.setText("");
        c.setAuthorFirstName("");
        c.setAuthorImage("");
        c.setCreatedAt(0L);
        return Optional.of(c);
    }

    @Override
    public void deleteComment(Integer adId, Integer commentId, String username) {
        // TODO: implement
    }
}
