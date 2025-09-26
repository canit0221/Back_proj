package com.ssafy.ssafit.favorite.model.service;

import com.ssafy.ssafit.favorite.model.dto.Favorite;
import com.ssafy.ssafit.favorite.model.dto.FavoriteView;
import com.ssafy.ssafit.favorite.model.repository.FavoriteRepository;
import com.ssafy.ssafit.favorite.model.repository.FavoriteRepositoryImpl;
import com.ssafy.ssafit.video.model.dto.Video;
import com.ssafy.ssafit.video.model.service.VideoService;
import com.ssafy.ssafit.video.model.service.VideoServiceImpl;
import java.util.List;
import java.util.stream.Collectors;

public class FavoriteServiceImpl implements FavoriteService {

    private static final FavoriteService instance = new FavoriteServiceImpl();

    private final FavoriteRepository repository = FavoriteRepositoryImpl.getInstance();
    private final VideoService videoService = VideoServiceImpl.getInstance();

    private FavoriteServiceImpl() {
    }

    public static FavoriteService getInstance() {
        return instance;
    }

    @Override
    public List<FavoriteView> getFavorites(int memberId) {
        return repository.selectByMember(memberId).stream()
                .map(favorite -> {
                    Video video = videoService.getVideo(favorite.getVideoId());
                    if (video == null) {
                        return null;
                    }
                    return new FavoriteView(video, favorite.getCreatedAt());
                })
                .filter(view -> view != null)
                .collect(Collectors.toList());
    }

    @Override
    public boolean isFavorite(int memberId, int videoId) {
        return repository.exists(memberId, videoId);
    }

    @Override
    public void addFavorite(int memberId, int videoId) {
        if (repository.exists(memberId, videoId)) {
            return;
        }
        Video video = videoService.getVideo(videoId);
        if (video == null) {
            return;
        }
        repository.insert(new Favorite(memberId, videoId));
    }

    @Override
    public void removeFavorite(int memberId, int videoId) {
        repository.delete(memberId, videoId);
    }
}