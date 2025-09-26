package com.ssafy.ssafit.review.model.repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import com.ssafy.ssafit.review.model.dto.Review;

public class ReviewRepositoryImpl implements ReviewRepository {

    private static ReviewRepository instance = new ReviewRepositoryImpl();

    private final List<Review> reviews = new ArrayList<>();
    private final AtomicInteger sequence = new AtomicInteger(0);

    private ReviewRepositoryImpl() {
    }

    public static ReviewRepository getInstance() {
        return instance;
    }

    @Override
    public List<Review> selectByVideoId(int videoId) {
        return reviews.stream()
                .filter(review -> review.getVideoId() == videoId)
                .sorted(Comparator.comparing(Review::getCreatedAt).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public Review selectOne(int id) {
        return reviews.stream()
                .filter(review -> review.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void insertReview(Review review) {
        review.setId(sequence.incrementAndGet());
        review.setCreatedAt(LocalDateTime.now());
        review.setUpdatedAt(review.getCreatedAt());
        reviews.add(review);
    }

    @Override
    public void updateReview(Review review) {
        review.setUpdatedAt(LocalDateTime.now());
        for (int i = 0; i < reviews.size(); i++) {
            if (reviews.get(i).getId() == review.getId()) {
                reviews.set(i, review);
                return;
            }
        }
    }

    @Override
    public void deleteReview(int id) {
        reviews.removeIf(review -> review.getId() == id);
    }
}
