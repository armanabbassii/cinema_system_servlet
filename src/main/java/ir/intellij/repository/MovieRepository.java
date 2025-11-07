package ir.intellij.repository;


import ir.intellij.model.Movie;

import java.util.List;
import java.util.Optional;

public interface MovieRepository {
    void createMovie(Movie movie);
    void updateMovie(Movie movie);
    void deleteMovie(Long id);
    List<Movie> movieList();
    Movie getMovie(Long id);
    Movie findByTitle(String title);
    Movie findById(Long id);
    List<Movie> searchMovies(String query);
}
