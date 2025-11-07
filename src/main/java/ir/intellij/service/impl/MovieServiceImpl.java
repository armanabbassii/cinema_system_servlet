package ir.intellij.service.impl;


import ir.intellij.model.Movie;
import ir.intellij.repository.MovieRepository;
import ir.intellij.repository.impl.MovieRepositoryImpl;
import ir.intellij.service.MovieService;

import java.util.List;
import java.util.Optional;

public class MovieServiceImpl implements MovieService {
    MovieRepository movieRepository = new MovieRepositoryImpl();

    @Override
    public void createMovie(Movie movie) {
        movieRepository.createMovie(movie);
    }

    @Override
    public void updateMovie(Movie movie) {
        movieRepository.updateMovie(movie);
    }

    @Override
    public List<Movie> movieList() {
        return movieRepository.movieList();
    }

    @Override
    public List<Movie> searchMovies(String query) {
        return movieRepository.searchMovies(query);
    }

    @Override
    public Movie findByTitle(String title) {
        return movieRepository.findByTitle(title);
    }

    @Override
    public Movie findById(Long id) {
        return movieRepository.findById(id);
    }
}
