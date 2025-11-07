package ir.intellij.service.impl;

import ir.intellij.model.Movie;
import ir.intellij.model.User;
import ir.intellij.repository.WatchListRepository;
import ir.intellij.repository.impl.WatchListRepositoryImpl;
import ir.intellij.service.WatchListService;

import java.util.List;

public class WatchListServiceImpl implements WatchListService {
    WatchListRepository watchListRepository = new WatchListRepositoryImpl();

    @Override
    public List<Movie> getWatchList(User user) {
        return List.of();
    }

    @Override
    public long countWatchListForUser(User user) {
        return 0;
    }

    @Override
    public void removeFromWatchList(User user, Movie movie) {
        watchListRepository.removeFromWatchList(user, movie);
    }
}
