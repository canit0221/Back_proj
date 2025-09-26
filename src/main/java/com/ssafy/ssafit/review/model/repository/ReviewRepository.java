package com.ssafy.ssafit.review.model.repository;

import java.util.List;

import com.ssafy.ssafit.review.model.dto.Review;

public interface ReviewRepository {

    List<Review> selectByVideoId(int videoId);

    Review selectOne(int id);

    void insertReview(Review review);

    void updateReview(Review review);

    void deleteReview(int id);
}
