package ir.intellij.repository.impl;

import ir.intellij.model.Movie;
import ir.intellij.model.User;
import ir.intellij.model.WatchList;
import ir.intellij.repository.WatchListRepository;
import ir.intellij.util.Connection;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class WatchListRepositoryImpl implements WatchListRepository {

    @Override
    public void addToWatchList(User user, Movie movie) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            List<WatchList> movieWatchLists = em.createQuery("from WatchList w where w.user = :user AND w.movie = :movie", WatchList.class)
                    .setParameter("user",user)
                    .setParameter("movie",movie)
                    .getResultList();

            if(movieWatchLists.isEmpty()){
                em.persist(new WatchList(user, movie));
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            em.close();
        }


    }


    @Override
    public List<Movie> getWatchList(User user) {
        if (user == null) return new ArrayList<>();
        EntityManager em = Connection.getConnection();
        try {
            return em.createQuery("select w.movie from WatchList w where w.user = :user", Movie.class)
                    .setParameter("user", user)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public long countWatchListForUser(User user) {
        EntityManager em = Connection.getConnection();
        try {
            return em.createQuery("select COUNT(w) from WatchList w where w.user = :user", Long.class)
                    .setParameter("user", user)
                    .getSingleResult();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void removeFromWatchList(User user, Movie movie) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            List<WatchList> watchLists = em.createQuery(
                            "from WatchList w where w.user = :user AND w.movie = :movie", WatchList.class)
                    .setParameter("user", user)
                    .setParameter("movie", movie)
                    .getResultList();

            if (!watchLists.isEmpty()) {
                em.remove(watchLists.getFirst());
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }


}
