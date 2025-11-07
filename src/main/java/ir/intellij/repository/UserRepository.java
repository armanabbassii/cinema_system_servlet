package ir.intellij.repository;



import ir.intellij.model.Movie;
import ir.intellij.model.User;

import java.util.List;

public interface UserRepository {
    User save(User user);
    void update (User user);
//    List<User> userList();
//    void addMovieToUser(Long userId , Long movieId);
//    List<Movie> listMoviesAddedToUser(Long userId);
    User findByUsername(String username);
    User findById(Long id);

}
