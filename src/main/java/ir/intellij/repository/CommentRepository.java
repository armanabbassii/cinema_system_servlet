package ir.intellij.repository;

import ir.intellij.model.Comment;
import ir.intellij.repository.impl.CommentRepositoryImpl;

import java.util.List;

public interface CommentRepository {
    void addComment(Comment comment);

    List<Comment> commentList(Long movieId);
}
