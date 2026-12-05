package ru.skypro.homework.service.impl;

import org.springframework.stereotype.Service;
import ru.skypro.homework.dto.Comment;
import ru.skypro.homework.dto.Comments;
import ru.skypro.homework.dto.CreateOrUpdateComment;
import ru.skypro.homework.service.CommentService;

import java.util.Collections;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Override
    public Comments getComments(Integer adId) {
        Comments comments = new Comments();
        comments.setCount(0);
        comments.setResults(Collections.emptyList());
        return comments;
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
    public Comment updateComment(Integer adId, Integer commentId, CreateOrUpdateComment comment, String username) {
        Comment c = new Comment();
        c.setPk(commentId);
        c.setAuthor(0);
        c.setText("");
        c.setAuthorFirstName("");
        c.setAuthorImage("");
        c.setCreatedAt(0L);
        return c;
    }

    @Override
    public void deleteComment(Integer adId, Integer commentId, String username) {
        // TODO: implement
    }
}
