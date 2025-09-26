package com.ssafy.ssafit.video.model.repository;

import com.ssafy.ssafit.video.model.dto.Video;
import java.util.List;

public interface VideoRepository {

    List<Video> selectAll(String part, String sort);

    default List<Video> selectAll() {
        return selectAll(null, null);
    }

    Video selectOne(int id);

    void insertVideo(Video video);

    void updateVideo(Video video);

    void deleteVideo(int id);

    void increaseHit(int id);
}