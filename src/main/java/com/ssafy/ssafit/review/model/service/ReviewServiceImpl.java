package com.ssafy.ssafit.review.model.service;

import java.util.List;

import com.ssafy.ssafit.review.model.dto.Review;
import com.ssafy.ssafit.review.model.repository.ReviewRepository;
import com.ssafy.ssafit.review.model.repository.ReviewRepositoryImpl;

public class ReviewServiceImpl implements ReviewService {

    private static ReviewService service = new ReviewServiceImpl();
    private final ReviewRepository repository = ReviewRepositoryImpl.getInstance();

    private ReviewServiceImpl() {
    }

    public static ReviewService getInstance() {
        return service;
    }

    @Override
    public List<Review> getReviews(int videoId) {
        return repository.selectByVideoId(videoId);
    }

    @Override
    public Review getReview(int id) {
        return repository.selectOne(id);
    }

    @Override
    public void writeReview(Review review) {
        repository.insertReview(review);
    }

    @Override
    public void modifyReview(Review review) {
        repository.updateReview(review);
    }

    @Override
    public void removeReview(int id) {
        repository.deleteReview(id);
    }
}
