package ir.intellij.service;


import ir.intellij.model.Movie;
import ir.intellij.model.Role;
import ir.intellij.model.User;

import java.util.List;

public interface UserService {
    User save(User user);
    void update (User user);
    User findByUsername(String username);
    User register(String username, String email, String password, Role userRole);
    User login(String username, String password);
    User findById(Long id);

//    List<User> userList();
//    void addMovieToUser(Long userId , Long movieId);
//    List<Movie> listMoviesAddedToUser(Long userId);


}
