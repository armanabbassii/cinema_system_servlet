package ir.intellij.repository.impl;

import ir.intellij.model.Rating;
import ir.intellij.repository.RatingRepository;
import ir.intellij.util.Connection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;
public class RatingRepositoryImpl implements RatingRepository {
    @Override
    public void addRate(Rating rating) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            em.persist(rating);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Rating> ratingFindByMovieId(Long movieId) {
        EntityManager em = Connection.getConnection();
        try {
            TypedQuery<Rating> query = em.createQuery(
                    "select r from Rating r where r.movie.id = :movieId",
                    Rating.class);
            query.setParameter("movieId", movieId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Double calculateAverageRating(Long movieId) {
        EntityManager em = Connection.getConnection();
        try {
            TypedQuery<Double> query = em.createQuery(
                    "select AVG(r.ratingValue) from Rating r where r.movie.id = :movieId",
                    Double.class);
            query.setParameter("movieId", movieId);
            Double avg = query.getSingleResult();
             //return avg;
            // for prevent nullPointerException
            return (avg != null ? avg : 0.0);
        } finally {
            em.close();
        }
    }
}
