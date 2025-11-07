package ir.intellij.repository;

import ir.intellij.model.Rating;

import java.util.List;

public interface RatingRepository {
    void addRate(Rating rating);
    List<Rating> ratingFindByMovieId(Long movieId);
    Double calculateAverageRating(Long movieId);
}
