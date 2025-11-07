package ir.intellij.service;

import ir.intellij.model.Rating;

import java.util.List;

public interface RatingService {
    void addRate(Rating rating);
    List<Rating> ratingFindByMovieId(Long movieId);
    Double calculateAverageRating(Long movieId);
}
