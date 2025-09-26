package com.ssafy.ssafit.favorite.model.dto;

import com.ssafy.ssafit.video.model.dto.Video;
import java.time.LocalDateTime;

public class FavoriteView {

    private final Video video;
    private final LocalDateTime createdAt;

    public FavoriteView(Video video, LocalDateTime createdAt) {
        this.video = video;
        this.createdAt = createdAt;
    }

    public Video getVideo() {
        return video;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}