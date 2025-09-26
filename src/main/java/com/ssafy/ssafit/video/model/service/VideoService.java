package com.ssafy.ssafit.video.model.service;

import com.ssafy.ssafit.video.model.dto.Video;
import java.util.List;

public interface VideoService {

    List<Video> getList(String part, String sort);

    default List<Video> getList() {
        return getList(null, null);
    }

    Video getVideo(int id);

    void createVideo(Video video);

    void modifyVideo(Video video);

    void removeVideo(int id);

    void increaseHit(int id);
}