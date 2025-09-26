package com.ssafy.ssafit.video.model.repository;

import com.ssafy.ssafit.video.model.dto.Video;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class VideoRepositoryImpl implements VideoRepository {

    private static final VideoRepository instance = new VideoRepositoryImpl();

    private final List<Video> videos = new ArrayList<>();
    private final AtomicInteger sequence = new AtomicInteger(0);

    private VideoRepositoryImpl() {
        seed();
    }

    public static VideoRepository getInstance() {
        return instance;
    }

    @Override
    public List<Video> selectAll(String part, String sort) {
        Stream<Video> stream = videos.stream();

        if (part != null && !part.isBlank()) {
            String criteria = part.trim().toLowerCase();
            stream = stream.filter(video -> video.getPart() != null
                    && video.getPart().toLowerCase().equals(criteria));
        }

        Comparator<Video> comparator;
        if ("popular".equalsIgnoreCase(sort)) {
            comparator = Comparator.comparingInt(Video::getHit).reversed();
        } else if ("rating".equalsIgnoreCase(sort)) {
            comparator = Comparator.comparingDouble(Video::getAvgRating).reversed();
        } else {
            comparator = Comparator.comparingInt(Video::getId);
        }

        Comparator<Video> finalComparator = comparator.thenComparingInt(Video::getId);
        return stream.sorted(finalComparator).collect(Collectors.toList());
    }

    @Override
    public Video selectOne(int id) {
        return videos.stream()
                .filter(video -> video.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void insertVideo(Video video) {
        video.setId(sequence.incrementAndGet());
        if (video.getThumbnail() == null) {
            video.setThumbnail("");
        }
        videos.add(video);
    }

    @Override
    public void updateVideo(Video video) {
        for (int i = 0; i < videos.size(); i++) {
            if (videos.get(i).getId() == video.getId()) {
                videos.set(i, video);
                return;
            }
        }
    }

    @Override
    public void deleteVideo(int id) {
        videos.removeIf(video -> video.getId() == id);
    }

    @Override
    public void increaseHit(int id) {
        videos.stream()
                .filter(video -> video.getId() == id)
                .findFirst()
                .ifPresent(video -> video.setHit(video.getHit() + 1));
    }

    private void seed() {
        Video lower = new Video("Lower Body Burner 30", "leg", "intermediate", 30,
                "https://youtu.be/sample1", "https://img.youtube.com/vi/sample1/hqdefault.jpg",
                "하체 근력과 지구력을 동시에 끌어올리는 30분 루틴");
        lower.setHit(152);
        lower.setAvgRating(4.6);
        insertVideo(lower);

        Video upper = new Video("Upper Body Strength", "upper", "beginner", 20,
                "https://youtu.be/sample2", "https://img.youtube.com/vi/sample2/hqdefault.jpg",
                "처음 시작하는 사람을 위한 상체 근력 강화" );
        upper.setHit(89);
        upper.setAvgRating(4.2);
        insertVideo(upper);

        Video core = new Video("Core Tabata", "core", "advanced", 15,
                "https://youtu.be/sample3", "https://img.youtube.com/vi/sample3/hqdefault.jpg",
                "고강도 타바타 코어 집중 프로그램");
        core.setHit(210);
        core.setAvgRating(4.9);
        insertVideo(core);
    }
}