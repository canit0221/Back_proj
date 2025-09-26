package com.ssafy.ssafit.favorite.model.service;

import com.ssafy.ssafit.favorite.model.dto.FavoriteView;
import java.util.List;

public interface FavoriteService {

    List<FavoriteView> getFavorites(int memberId);

    boolean isFavorite(int memberId, int videoId);

    void addFavorite(int memberId, int videoId);

    void removeFavorite(int memberId, int videoId);
}