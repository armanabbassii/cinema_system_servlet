package ir.intellij.repository.impl;

import ir.intellij.model.Comment;
import ir.intellij.repository.CommentRepository;
import ir.intellij.util.Connection;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CommentRepositoryImpl implements CommentRepository {


    @Override
    public void addComment(Comment comment) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            em.persist(comment);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Comment> commentList(Long movieId) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            TypedQuery<Comment> query = em.createQuery("select c from Comment c WHERE c.movie.id = :movieId ", Comment.class);
            query.setParameter("movieId", movieId);
            return query.getResultList();

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }

}

