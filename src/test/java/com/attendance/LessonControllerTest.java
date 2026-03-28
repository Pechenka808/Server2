package com.attendance;

import com.attendance.controller.LessonController;
import com.attendance.dto.request.lesson.AddLessonRequest;
import com.attendance.dto.request.lesson.DeleteLessonRequest;
import com.attendance.dto.request.lesson.EditLessonRequest;
import com.attendance.dto.request.lesson.GetLessonByIdRequest;
import com.attendance.dto.request.lesson.GetLessonsByGroupRequest;
import com.attendance.dto.request.lesson.GetLessonsByTeacherRequest;
import com.attendance.dto.response.LessonDetailsResponse;
import com.attendance.dto.response.LessonResponse;
import com.attendance.http.ResponseEntity;
import com.attendance.service.LessonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class LessonControllerTest {
    private LessonService lessonService;
    private LessonController lessonController;

    @BeforeEach
    void setUp() {
        lessonService = mock(LessonService.class);
        lessonController = new LessonController(lessonService);
    }

    @Test
    void getLessonsByGroup_shouldReturn200() {
        when(lessonService.getLessonsByGroup(any()))
                .thenReturn(List.of(
                        new LessonResponse(1, 1, 1, 1, 2, "2025-06-01")
                ));

        ResponseEntity<?> response = lessonController.getLessonsByGroup(
                new GetLessonsByGroupRequest("2025-06-01", "2025-06-30", 1)
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void getLessonsByGroup_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = lessonController.getLessonsByGroup(
                new GetLessonsByGroupRequest("bad-date", "2025-06-30", 1)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getLessonsByTeacher_shouldReturn200() {
        when(lessonService.getLessonsByTeacher(any()))
                .thenReturn(List.of(
                        new LessonResponse(1, 1, 1, 1, 2, "2025-06-01")
                ));

        ResponseEntity<?> response = lessonController.getLessonsByTeacher(
                new GetLessonsByTeacherRequest("2025-06-01", "2025-06-30", 1)
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void getLessonById_shouldReturn200() {
        when(lessonService.getLessonById(any()))
                .thenReturn(new LessonDetailsResponse(
                        1, 1, 1, 1, 2, "2025-06-01", new ArrayList<Integer>()
                ));

        ResponseEntity<?> response = lessonController.getLessonById(new GetLessonByIdRequest(1));

        assertEquals(200, response.getStatus());
    }

    @Test
    void getLessonById_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = lessonController.getLessonById(new GetLessonByIdRequest(0));

        assertEquals(400, response.getStatus());
    }

    @Test
    void addLesson_shouldReturn201() {
        when(lessonService.addLesson(any()))
                .thenReturn(new LessonResponse(1, 1, 1, 1, 2, "2025-06-01"));

        ResponseEntity<?> response = lessonController.addLesson(
                new AddLessonRequest(1, 1, 1, 2, "2025-06-01")
        );

        assertEquals(201, response.getStatus());
    }

    @Test
    void addLesson_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = lessonController.addLesson(
                new AddLessonRequest(1, 1, 1, 10, "2025-06-01")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void editLesson_shouldReturn200() {
        when(lessonService.editLesson(any()))
                .thenReturn(new LessonResponse(1, 1, 1, 1, 3, "2025-06-02"));

        ResponseEntity<?> response = lessonController.editLesson(
                new EditLessonRequest(1, 1, 1, 1, 3, "2025-06-02")
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void deleteLesson_shouldReturn204() {
        doNothing().when(lessonService).deleteLesson(any());

        ResponseEntity<?> response = lessonController.deleteLesson(new DeleteLessonRequest(1));

        assertEquals(204, response.getStatus());
    }

    @Test
    void serviceIllegalArgument_shouldReturn400() {
        when(lessonService.addLesson(any()))
                .thenThrow(new IllegalArgumentException("Group not found"));

        ResponseEntity<?> response = lessonController.addLesson(
                new AddLessonRequest(1, 1, 1, 2, "2025-06-01")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void serviceUnexpectedException_shouldReturn422() {
        when(lessonService.addLesson(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = lessonController.addLesson(
                new AddLessonRequest(1, 1, 1, 2, "2025-06-01")
        );

        assertEquals(422, response.getStatus());
    }
}