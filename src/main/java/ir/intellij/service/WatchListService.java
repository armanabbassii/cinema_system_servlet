package ir.intellij.service;

import ir.intellij.model.Movie;
import ir.intellij.model.User;

import java.util.List;

public interface WatchListService {
    List<Movie> getWatchList(User user);
    long countWatchListForUser(User user);
    void removeFromWatchList(User user, Movie movie);
}
