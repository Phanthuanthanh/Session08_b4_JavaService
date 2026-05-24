package com.example.b4.entity;

public class LessonVideo {

    private final Long id;
    private final Long courseId;
    private final String videoUrl;
    private final Boolean isFree;

    public LessonVideo(Long id, Long courseId, String videoUrl, Boolean isFree) {
        this.id = id;
        this.courseId = courseId;
        this.videoUrl = videoUrl;
        this.isFree = isFree;
    }

    public Long getId() {
        return id;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public Boolean getIsFree() {
        return isFree;
    }

    public boolean isFreeLesson() {
        return Boolean.TRUE.equals(isFree);
    }
}

