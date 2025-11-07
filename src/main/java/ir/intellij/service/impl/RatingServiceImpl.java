package ir.intellij.service.impl;

import ir.intellij.model.Rating;
import ir.intellij.repository.RatingRepository;
import ir.intellij.repository.impl.RatingRepositoryImpl;
import ir.intellij.service.RatingService;

import java.util.List;

public class RatingServiceImpl implements RatingService {
RatingRepository ratingRepository = new RatingRepositoryImpl();

    @Override
    public void addRate(Rating rating) {
        ratingRepository.addRate(rating);

    }

    @Override
    public List<Rating> ratingFindByMovieId(Long movieId) {
        return ratingRepository.ratingFindByMovieId(movieId);
    }

    @Override
    public Double calculateAverageRating(Long movieId) {
        return ratingRepository.calculateAverageRating(movieId);
    }
}
