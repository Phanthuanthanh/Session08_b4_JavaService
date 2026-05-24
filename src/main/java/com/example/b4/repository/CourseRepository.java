package com.example.b4.repository;

import com.example.b4.entity.Course;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CourseRepository {

    private final Map<Long, Course> courses = new ConcurrentHashMap<>();

    @PostConstruct
    void init() {
        courses.put(1L, new Course(1L, "Spring Boot Fundamentals"));
        courses.put(2L, new Course(2L, "Advanced Java"));
    }

    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(courses.get(id));
    }
}

