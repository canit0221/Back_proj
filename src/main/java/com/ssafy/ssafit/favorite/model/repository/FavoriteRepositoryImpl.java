package com.ssafy.ssafit.favorite.model.repository;

import com.ssafy.ssafit.favorite.model.dto.Favorite;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FavoriteRepositoryImpl implements FavoriteRepository {

    private static final FavoriteRepository instance = new FavoriteRepositoryImpl();

    private final List<Favorite> favorites = new ArrayList<>();

    private FavoriteRepositoryImpl() {
    }

    public static FavoriteRepository getInstance() {
        return instance;
    }

    @Override
    public List<Favorite> selectByMember(int memberId) {
        return favorites.stream()
                .filter(favorite -> favorite.getMemberId() == memberId)
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Override
    public boolean exists(int memberId, int videoId) {
        return favorites.stream()
                .anyMatch(favorite -> favorite.getMemberId() == memberId && favorite.getVideoId() == videoId);
    }

    @Override
    public void insert(Favorite favorite) {
        favorite.setCreatedAt(LocalDateTime.now());
        favorites.add(favorite);
    }

    @Override
    public void delete(int memberId, int videoId) {
        favorites.removeIf(favorite -> favorite.getMemberId() == memberId && favorite.getVideoId() == videoId);
    }
}