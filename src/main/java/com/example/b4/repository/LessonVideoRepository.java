package com.example.b4.repository;

import com.example.b4.entity.LessonVideo;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class LessonVideoRepository {

    private final Map<Long, LessonVideo> lessonVideos = new ConcurrentHashMap<>();

    @PostConstruct
    void init() {
        lessonVideos.put(105L, new LessonVideo(105L, 1L, "https://cdn.example.com/videos/105.mp4", Boolean.FALSE));
        lessonVideos.put(106L, new LessonVideo(106L, 2L, "https://cdn.example.com/videos/106.mp4", Boolean.TRUE));
    }

    public Optional<LessonVideo> findById(Long id) {
        return Optional.ofNullable(lessonVideos.get(id));
    }
}

