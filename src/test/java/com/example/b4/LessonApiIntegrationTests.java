package com.example.b4;

import com.example.b4.exception.AccessDeniedException;
import com.example.b4.service.LessonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class LessonApiIntegrationTests {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private LessonService lessonService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void watchLesson_returnsVideoUrl_whenUserPurchasedCourse() throws Exception {
        mockMvc.perform(get("/api/lessons/watch")
                        .header("X-User", "alice")
                        .param("lessonId", "105")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.videoUrl").value("https://cdn.example.com/videos/105.mp4"));
    }

    @Test
    void watchLesson_returnsForbiddenJson_whenCourseNotPurchased() throws Exception {
        mockMvc.perform(get("/api/lessons/watch")
                        .header("X-User", "bob")
                        .param("lessonId", "105")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.status").value(403))
                .andExpect(jsonPath("$.error").value("Forbidden"))
                .andExpect(jsonPath("$.message").value("You have not purchased this course yet."))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void watchLesson_returnsNotFoundJson_whenLessonMissing() throws Exception {
        mockMvc.perform(get("/api/lessons/watch")
                        .header("X-User", "alice")
                        .param("lessonId", "999")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Lesson video not found for id 999."))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void watchLesson_returnsBadRequestJson_whenLessonIdIsInvalid() throws Exception {
        mockMvc.perform(get("/api/lessons/watch")
                        .header("X-User", "alice")
                        .param("lessonId", "0")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void serviceException_isLoggedByAspect(CapturedOutput output) {
        assertThatThrownBy(() -> lessonService.watchLesson("bob", 105L))
                .isInstanceOf(AccessDeniedException.class);

        assertThat(output.getOut())
                .contains("[SECURE-LOG]")
                .contains("com.example.b4.service.LessonService")
                .contains("watchLesson")
                .contains("You have not purchased this course yet.");
    }
}


