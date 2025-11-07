package ir.intellij.service.impl;


import ir.intellij.model.Movie;
import ir.intellij.model.Role;
import ir.intellij.model.User;
import ir.intellij.repository.UserRepository;
import ir.intellij.repository.impl.UserRepositoryImpl;
import ir.intellij.service.UserService;
import ir.intellij.util.PasswordUtil;

import java.util.List;

public class UserServiceImpl implements UserService {
    UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public User save(User user) {
        userRepository.save(user);
        return user;
    }

    @Override
    public User register(String username, String email, String password, Role userRole) {
        if (username == null || password == null ) {
            throw new RuntimeException("Required Fields missing null");
        }
        if (userRepository.findByUsername(username) != null) {
            throw new RuntimeException("username is exist, please choose another username");
        }
        if ( userRole == null){
            userRole = Role.USER;
        }


        String hashPassword = PasswordUtil.encode(password);
        User user = User.builder()
                .username(username)
                .password(hashPassword)
                .email(email)
                .role(userRole)
                .build();
        return userRepository.save(user);
    }

    @Override
    public User login(String username, String password) {
        if (username == null || password == null) {
            throw new RuntimeException("Invalid username or password");
        }
        User foundUser = userRepository.findByUsername(username);
        if (foundUser == null) {
            throw new RuntimeException("invalid username");
        }
        if (!PasswordUtil.verify(password, foundUser.getPassword())) {
            throw new RuntimeException("invalid password");
        }
        return foundUser;
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public void update(User user) {
        userRepository.update(user);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    //    @Override
//    public List<Movie> listMoviesAddedToUser(Long userId) {
//        return userRepository.listMoviesAddedToUser(userId);
//    }


//    @Override
//    public List<User> userList() {
//        return userRepository.userList();
//    }

//    @Override
//    public void addMovieToUser(Long userId, Long movieId) {
//        userRepository.addMovieToUser(userId, movieId);
//    }
}

