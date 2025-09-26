package com.ssafy.ssafit.follow.model.dto;

import com.ssafy.ssafit.member.model.dto.Member;
import java.time.LocalDateTime;

public class FollowView {

    private final Member member;
    private final LocalDateTime createdAt;

    public FollowView(Member member, LocalDateTime createdAt) {
        this.member = member;
        this.createdAt = createdAt;
    }

    public Member getMember() {
        return member;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}