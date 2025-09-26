package com.ssafy.ssafit.follow.model.repository;

import com.ssafy.ssafit.follow.model.dto.Follow;
import java.util.List;

public interface FollowRepository {

    List<Follow> selectFollowings(int followerId);

    List<Follow> selectFollowers(int followeeId);

    boolean exists(int followerId, int followeeId);

    void insert(Follow follow);

    void delete(int followerId, int followeeId);
}