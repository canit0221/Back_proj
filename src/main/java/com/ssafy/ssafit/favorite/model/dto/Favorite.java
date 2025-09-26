package com.ssafy.ssafit.favorite.model.dto;

import java.time.LocalDateTime;

public class Favorite {

    private int memberId;
    private int videoId;
    private LocalDateTime createdAt;

    public Favorite() {
    }

    public Favorite(int memberId, int videoId) {
        this.memberId = memberId;
        this.videoId = videoId;
        this.createdAt = LocalDateTime.now();
    }

    public Favorite(int memberId, int videoId, LocalDateTime createdAt) {
        this.memberId = memberId;
        this.videoId = videoId;
        this.createdAt = createdAt;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getVideoId() {
        return videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}