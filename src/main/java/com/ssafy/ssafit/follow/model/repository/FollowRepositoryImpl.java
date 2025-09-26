package com.ssafy.ssafit.follow.model.repository;

import com.ssafy.ssafit.follow.model.dto.Follow;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FollowRepositoryImpl implements FollowRepository {

    private static final FollowRepository instance = new FollowRepositoryImpl();

    private final List<Follow> follows = new ArrayList<>();

    private FollowRepositoryImpl() {
    }

    public static FollowRepository getInstance() {
        return instance;
    }

    @Override
    public List<Follow> selectFollowings(int followerId) {
        return follows.stream()
                .filter(f -> f.getFollowerId() == followerId)
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Follow> selectFollowers(int followeeId) {
        return follows.stream()
                .filter(f -> f.getFolloweeId() == followeeId)
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Override
    public boolean exists(int followerId, int followeeId) {
        return follows.stream()
                .anyMatch(f -> f.getFollowerId() == followerId && f.getFolloweeId() == followeeId);
    }

    @Override
    public void insert(Follow follow) {
        follow.setCreatedAt(LocalDateTime.now());
        follows.add(follow);
    }

    @Override
    public void delete(int followerId, int followeeId) {
        follows.removeIf(f -> f.getFollowerId() == followerId && f.getFolloweeId() == followeeId);
    }
}