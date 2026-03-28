package com.attendance;

import com.attendance.controller.TeacherController;
import com.attendance.dto.request.teacher.AddTeacherRequest;
import com.attendance.dto.request.teacher.DeleteTeacherRequest;
import com.attendance.dto.request.teacher.EditTeacherRequest;
import com.attendance.dto.request.teacher.GetTeacherByIdRequest;
import com.attendance.dto.request.teacher.GetTeachersRequest;
import com.attendance.dto.response.TeacherResponse;
import com.attendance.http.ResponseEntity;
import com.attendance.service.TeacherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class TeacherControllerTest {
    private TeacherService teacherService;
    private TeacherController teacherController;

    @BeforeEach
    void setUp() {
        teacherService = mock(TeacherService.class);
        teacherController = new TeacherController(teacherService);
    }

    @Test
    void getTeachers_shouldReturn200() {
        when(teacherService.getTeachers(any()))
                .thenReturn(List.of(
                        new TeacherResponse(1, "Ivanov", "Ivan", "Ivanovich", "ACTIVE")
                ));

        ResponseEntity<?> response = teacherController.getTeachers(new GetTeachersRequest());

        assertEquals(200, response.getStatus());
    }

    @Test
    void getTeacherById_shouldReturn200() {
        when(teacherService.getTeacherById(any()))
                .thenReturn(new TeacherResponse(1, "Ivanov", "Ivan", "Ivanovich", "ACTIVE"));

        ResponseEntity<?> response = teacherController.getTeacherById(new GetTeacherByIdRequest(1));

        assertEquals(200, response.getStatus());
    }

    @Test
    void getTeacherById_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = teacherController.getTeacherById(new GetTeacherByIdRequest(0));

        assertEquals(400, response.getStatus());
    }

    @Test
    void addTeacher_shouldReturn201() {
        when(teacherService.addTeacher(any()))
                .thenReturn(new TeacherResponse(1, "Ivanov", "Ivan", "Ivanovich", "ACTIVE"));

        ResponseEntity<?> response = teacherController.addTeacher(
                new AddTeacherRequest("Ivanov", "Ivan", "Ivanovich", "ACTIVE")
        );

        assertEquals(201, response.getStatus());
    }

    @Test
    void addTeacher_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = teacherController.addTeacher(
                new AddTeacherRequest("", "Ivan", "Ivanovich", "ACTIVE")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void editTeacher_shouldReturn200() {
        when(teacherService.editTeacher(any()))
                .thenReturn(new TeacherResponse(1, "Petrov", "Petr", "Petrovich", "ACTIVE"));

        ResponseEntity<?> response = teacherController.editTeacher(
                new EditTeacherRequest(1, "Petrov", "Petr", "Petrovich", "ACTIVE")
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void deleteTeacher_shouldReturn204() {
        doNothing().when(teacherService).deleteTeacher(any());

        ResponseEntity<?> response = teacherController.deleteTeacher(new DeleteTeacherRequest(1));

        assertEquals(204, response.getStatus());
    }

    @Test
    void serviceIllegalArgument_shouldReturn400() {
        when(teacherService.addTeacher(any()))
                .thenThrow(new IllegalArgumentException("Duplicate teacher"));

        ResponseEntity<?> response = teacherController.addTeacher(
                new AddTeacherRequest("Ivanov", "Ivan", "Ivanovich", "ACTIVE")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void serviceUnexpectedException_shouldReturn422() {
        when(teacherService.addTeacher(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = teacherController.addTeacher(
                new AddTeacherRequest("Ivanov", "Ivan", "Ivanovich", "ACTIVE")
        );

        assertEquals(422, response.getStatus());
    }
}