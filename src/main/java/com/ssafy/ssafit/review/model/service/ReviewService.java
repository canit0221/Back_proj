package com.ssafy.ssafit.review.model.service;

import java.util.List;

import com.ssafy.ssafit.review.model.dto.Review;

public interface ReviewService {

    List<Review> getReviews(int videoId);

    Review getReview(int id);

    void writeReview(Review review);

    void modifyReview(Review review);

    void removeReview(int id);
}
