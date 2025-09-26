package com.ssafy.ssafit.follow.model.service;

import com.ssafy.ssafit.follow.model.dto.Follow;
import com.ssafy.ssafit.follow.model.dto.FollowView;
import com.ssafy.ssafit.follow.model.repository.FollowRepository;
import com.ssafy.ssafit.follow.model.repository.FollowRepositoryImpl;
import com.ssafy.ssafit.member.model.dto.Member;
import com.ssafy.ssafit.member.model.service.MemberService;
import com.ssafy.ssafit.member.model.service.MemberServiceImpl;
import java.util.List;
import java.util.stream.Collectors;

public class FollowServiceImpl implements FollowService {

    private static final FollowService instance = new FollowServiceImpl();

    private final FollowRepository repository = FollowRepositoryImpl.getInstance();
    private final MemberService memberService = MemberServiceImpl.getInstance();

    private FollowServiceImpl() {
    }

    public static FollowService getInstance() {
        return instance;
    }

    @Override
    public List<FollowView> getFollowings(int memberId) {
        return repository.selectFollowings(memberId).stream()
                .map(follow -> {
                    Member target = memberService.getMember(follow.getFolloweeId());
                    if (target == null) {
                        return null;
                    }
                    return new FollowView(target, follow.getCreatedAt());
                })
                .filter(view -> view != null)
                .collect(Collectors.toList());
    }

    @Override
    public List<FollowView> getFollowers(int memberId) {
        return repository.selectFollowers(memberId).stream()
                .map(follow -> {
                    Member follower = memberService.getMember(follow.getFollowerId());
                    if (follower == null) {
                        return null;
                    }
                    return new FollowView(follower, follow.getCreatedAt());
                })
                .filter(view -> view != null)
                .collect(Collectors.toList());
    }

    @Override
    public boolean isFollowing(int followerId, int followeeId) {
        return repository.exists(followerId, followeeId);
    }

    @Override
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        if (repository.exists(followerId, followeeId)) {
            return;
        }
        Member follower = memberService.getMember(followerId);
        Member followee = memberService.getMember(followeeId);
        if (follower == null || followee == null) {
            return;
        }
        repository.insert(new Follow(followerId, followeeId));
    }

    @Override
    public void unfollow(int followerId, int followeeId) {
        repository.delete(followerId, followeeId);
    }
}