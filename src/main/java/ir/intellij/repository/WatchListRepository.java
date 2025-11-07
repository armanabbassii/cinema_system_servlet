package ir.intellij.repository;

import ir.intellij.model.Movie;
import ir.intellij.model.User;

import java.util.List;

public interface WatchListRepository {
    List<Movie> getWatchList(User user);
    long countWatchListForUser(User user);
    void removeFromWatchList(User user, Movie movie);
    void addToWatchList(User user, Movie movie);


}
