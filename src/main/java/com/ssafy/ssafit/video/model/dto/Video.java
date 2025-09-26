package com.ssafy.ssafit.video.model.dto;

public class Video {

    private int id;
    private String title;
    private String part;
    private String level;
    private int duration;
    private String url;
    private String thumbnail;
    private int hit;
    private double avgRating;
    private String description;

    public Video() {
    }

    public Video(int id, String title, String part, String level, int duration,
                 String url, String thumbnail, int hit, double avgRating, String description) {
        this.id = id;
        this.title = title;
        this.part = part;
        this.level = level;
        this.duration = duration;
        this.url = url;
        this.thumbnail = thumbnail;
        this.hit = hit;
        this.avgRating = avgRating;
        this.description = description;
    }

    public Video(int id, String title, String part, String level, int duration,
                 String url, String thumbnail, String description) {
        this(id, title, part, level, duration, url, thumbnail, 0, 0.0, description);
    }

    public Video(String title, String part, String level, int duration,
                 String url, String thumbnail, String description) {
        this(0, title, part, level, duration, url, thumbnail, 0, 0.0, description);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPart() {
        return part;
    }

    public void setPart(String part) {
        this.part = part;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public int getHit() {
        return hit;
    }

    public void setHit(int hit) {
        this.hit = hit;
    }

    public double getAvgRating() {
        return avgRating;
    }

    public void setAvgRating(double avgRating) {
        this.avgRating = avgRating;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}