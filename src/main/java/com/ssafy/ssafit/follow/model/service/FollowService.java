package com.ssafy.ssafit.follow.model.service;

import com.ssafy.ssafit.follow.model.dto.FollowView;
import java.util.List;

public interface FollowService {

    List<FollowView> getFollowings(int memberId);

    List<FollowView> getFollowers(int memberId);

    boolean isFollowing(int followerId, int followeeId);

    void follow(int followerId, int followeeId);

    void unfollow(int followerId, int followeeId);
}