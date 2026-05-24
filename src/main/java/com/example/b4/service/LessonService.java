package com.example.b4.service;

import com.example.b4.entity.Course;
import com.example.b4.entity.LessonVideo;
import com.example.b4.exception.AccessDeniedException;
import com.example.b4.exception.ResourceNotFoundException;
import com.example.b4.repository.CourseRepository;
import com.example.b4.repository.LessonVideoRepository;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class LessonService {

    private final CourseRepository courseRepository;
    private final LessonVideoRepository lessonVideoRepository;
    private final Map<String, Set<Long>> purchasedCoursesByUser = Map.of(
            "alice", Set.of(1L),
            "student1", Set.of(1L)
    );

    public LessonService(CourseRepository courseRepository, LessonVideoRepository lessonVideoRepository) {
        this.courseRepository = courseRepository;
        this.lessonVideoRepository = lessonVideoRepository;
    }

    public String watchLesson(String user, Long lessonId) {
        LessonVideo lessonVideo = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson video not found for id " + lessonId + "."));

        Course course = courseRepository.findById(lessonVideo.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found for lesson id " + lessonId + "."));

        if (!lessonVideo.isFreeLesson() && !hasPurchasedCourse(user, course.getId())) {
            throw new AccessDeniedException("You have not purchased this course yet.");
        }

        return lessonVideo.getVideoUrl();
    }

    private boolean hasPurchasedCourse(String user, Long courseId) {
        return purchasedCoursesByUser.getOrDefault(user, Set.of()).contains(courseId);
    }
}

