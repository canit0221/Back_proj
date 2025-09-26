package com.ssafy.ssafit.favorite.model.repository;

import com.ssafy.ssafit.favorite.model.dto.Favorite;
import java.util.List;

public interface FavoriteRepository {

    List<Favorite> selectByMember(int memberId);

    boolean exists(int memberId, int videoId);

    void insert(Favorite favorite);

    void delete(int memberId, int videoId);
}