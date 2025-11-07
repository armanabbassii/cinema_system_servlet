package ir.intellij.repository.impl;


import ir.intellij.model.Movie;
import ir.intellij.model.User;
import ir.intellij.repository.MovieRepository;
import ir.intellij.util.Connection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class MovieRepositoryImpl implements MovieRepository {


    @Override
    public void createMovie(Movie movie) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            em.persist(movie);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException("failed to add movie" + e.getMessage());
        } finally {
            em.close();
        }
    }


    @Override
    public void updateMovie(Movie movie) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            em.merge(movie);
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException("failed to update movie" + e.getMessage());
        }
    }

    @Override
    public void deleteMovie(Long id) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            Movie m = em.find(Movie.class, id);
            if (m != null) {
                em.remove(m);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException("failed to delete movie" + e.getMessage());
        } finally {
            em.close();
        }
    }

    @Override
    public Movie getMovie(Long id) {
        EntityManager em = Connection.getConnection();
        return em.find(Movie.class, id);
    }


    @Override
    public List<Movie> searchMovies(String query) {
        EntityManager em = Connection.getConnection();
        try{
            TypedQuery<Movie> searchQuery = em.createQuery ("select m from Movie m where m.title like :query or m.genre like :query", Movie.class);
            searchQuery.setParameter("query","%" + query + "%");
            return searchQuery.getResultList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Movie> movieList() {
        EntityManager em = Connection.getConnection();
        try {
            TypedQuery<Movie> query = em.createQuery("SELECT m FROM Movie m", Movie.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch movie list: " + e.getMessage(), e);
        } finally {
            em.close();
        }

    }

    @Override
    public Movie findByTitle(String title) {
        EntityManager em = Connection.getConnection();
        Movie movie = em.createQuery("select m from Movie m where m.title = :title", Movie.class)
                .setParameter("title", title).getSingleResult();

        return movie;
    }


    @Override
    public Movie findById(Long id) {
        EntityManager em = Connection.getConnection();
        try {
            TypedQuery<Movie> query = em.createQuery(
                    "SELECT m FROM Movie m WHERE m.id= :id", Movie.class);
            query.setParameter("id", id);

            List<Movie> result = query.getResultList();
            if (result.isEmpty()) {
                return null;
            }
            return result.get(0);

        } catch (Exception e) {
            throw new RuntimeException("Error finding movie by id: " + id, e);
        } finally {
            em.close();
        }
    }
}
