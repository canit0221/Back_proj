package com.ssafy.ssafit.video.model.service;

import com.ssafy.ssafit.video.model.dto.Video;
import com.ssafy.ssafit.video.model.repository.VideoRepository;
import com.ssafy.ssafit.video.model.repository.VideoRepositoryImpl;
import java.util.List;

public class VideoServiceImpl implements VideoService {

    private static final VideoService service = new VideoServiceImpl();
    private final VideoRepository repository = VideoRepositoryImpl.getInstance();

    private VideoServiceImpl() {
    }

    public static VideoService getInstance() {
        return service;
    }

    @Override
    public List<Video> getList(String part, String sort) {
        return repository.selectAll(part, sort);
    }

    @Override
    public Video getVideo(int id) {
        return repository.selectOne(id);
    }

    @Override
    public void createVideo(Video video) {
        repository.insertVideo(video);
    }

    @Override
    public void modifyVideo(Video video) {
        repository.updateVideo(video);
    }

    @Override
    public void removeVideo(int id) {
        repository.deleteVideo(id);
    }

    @Override
    public void increaseHit(int id) {
        repository.increaseHit(id);
    }
}