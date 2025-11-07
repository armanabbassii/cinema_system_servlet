package ir.intellij.repository.impl;


import ir.intellij.model.Movie;
import ir.intellij.model.User;
import ir.intellij.repository.UserRepository;
import ir.intellij.util.Connection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.hibernate.Hibernate;

import java.util.List;

public class UserRepositoryImpl implements UserRepository {


    @Override
    public User save(User user) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
        return user;
    }

    @Override
    public void update(User user) {
        EntityManager em = Connection.getConnection();
        try {
            em.getTransaction().begin();
            em.merge(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            em.close();
        }
    }

    @Override
    public User findByUsername(String username) {
        EntityManager em = Connection.getConnection();
        TypedQuery<User> query = em.createQuery("select u from User u where u.username = :user", User.class);
        query.setParameter("user", username);

        if (query.getResultList().isEmpty()) {
            return null;
        }
        return query.getResultList().getFirst();
    }

    @Override
    public User findById(Long id){
        EntityManager em = Connection.getConnection();
        try {
            TypedQuery<User> query = em.createQuery(
                    "SELECT u FROM User u WHERE u.id = :id", User.class);
            query.setParameter("id", id);

            List<User> result = query.getResultList();
            if (result.isEmpty()) {
                return null;
            }
            return result.get(0);

        } catch (Exception e) {
            throw new RuntimeException("Error finding user by id: " + id, e);
        } finally {
            em.close();
        }
    }


//    @Override
//    public List<User> userList() {
//        EntityManager em = Connection.getConnection();
//        return em.createQuery("select a from User a", User.class).getResultList();
//    }

//    @Override
//    public void addMovieToUser(Long userId, Long movieId) {
//        EntityManager em = Connection.getConnection();
//        try {
//            em.getTransaction().begin();
//            User user = em.find(User.class, userId);
//            Movie movie = em.find(Movie.class, movieId);
//            user.getWatchlist().add(movie);
//            em.merge(user);
//            em.getTransaction().commit();
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        } finally {
//            em.close();
//        }
//    }
//
//    @Override
//    public List<Movie> listMoviesAddedToUser(Long userId) {
//        EntityManager em = Connection.getConnection();
//        try {
//            User user = em.find(User.class, userId);
//            if (user == null) {
//                throw new RuntimeException("User not found");
//            }
//            Hibernate.initialize(user.getWatchlist());
//            return user.getWatchlist();
//        } finally {
//            em.close();
//        }
//    }


}
