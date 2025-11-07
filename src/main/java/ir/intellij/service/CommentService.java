package ir.intellij.service;

import ir.intellij.model.Comment;

import java.util.List;

public interface CommentService {
    void addComment(Comment comment);
    List<Comment> commentList(Long movieId);
}
