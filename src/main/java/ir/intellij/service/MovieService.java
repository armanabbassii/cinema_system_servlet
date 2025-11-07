package ir.intellij.service;


import ir.intellij.model.Movie;

import java.util.List;
import java.util.Optional;

public interface MovieService {
    void createMovie(Movie movie);
    void updateMovie (Movie movie);
    List<Movie> movieList();
    Movie findByTitle(String title);
    Movie findById(Long id);
    List<Movie> searchMovies(String query);
}
