package com.example.b4.controller;

import com.example.b4.service.LessonService;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@Validated
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/api/lessons/watch")
    public Map<String, String> watchLesson(
            @RequestHeader("X-User") String user,
            @RequestParam @Min(1) Long lessonId
    ) {
        return Map.of("videoUrl", lessonService.watchLesson(user, lessonId));
    }
}

