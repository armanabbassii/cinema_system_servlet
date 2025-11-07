package ir.intellij.service.impl;

import ir.intellij.model.Comment;
import ir.intellij.repository.CommentRepository;
import ir.intellij.repository.impl.CommentRepositoryImpl;
import ir.intellij.service.CommentService;

import java.util.List;

public class CommentServiceImpl implements CommentService {
     CommentRepository commentRepository = new CommentRepositoryImpl();

    @Override
    public void addComment(Comment comment) {
        commentRepository.addComment(comment);

    }

    @Override
    public List<Comment> commentList(Long movieId) {
        return commentRepository.commentList(movieId);
    }
}
