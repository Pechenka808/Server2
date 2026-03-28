package com.attendance;

import com.attendance.controller.StudentController;
import com.attendance.dto.request.student.AddStudentRequest;
import com.attendance.dto.request.student.DeleteStudentRequest;
import com.attendance.dto.request.student.EditStudentRequest;
import com.attendance.dto.request.student.GetStudentByIdRequest;
import com.attendance.dto.request.student.GetStudentsByGroupRequest;
import com.attendance.dto.response.StudentResponse;
import com.attendance.http.ResponseEntity;
import com.attendance.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class StudentControllerTest {
    private StudentService studentService;
    private StudentController studentController;

    @BeforeEach
    void setUp() {
        studentService = mock(StudentService.class);
        studentController = new StudentController(studentService);
    }

    @Test
    void getStudentsByGroup_shouldReturn200() {
        when(studentService.getStudentsByGroup(any()))
                .thenReturn(List.of(
                        new StudentResponse(1, "Ivanov", "Ivan", "Ivanovich", 1, "STUDYING")
                ));

        ResponseEntity<?> response = studentController.getStudentsByGroup(
                new GetStudentsByGroupRequest(1)
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void getStudentsByGroup_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentController.getStudentsByGroup(
                new GetStudentsByGroupRequest(0)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getStudentsByGroup_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentService.getStudentsByGroup(any()))
                .thenThrow(new IllegalArgumentException("Student group not found"));

        ResponseEntity<?> response = studentController.getStudentsByGroup(
                new GetStudentsByGroupRequest(1)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getStudentsByGroup_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentService.getStudentsByGroup(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentController.getStudentsByGroup(
                new GetStudentsByGroupRequest(1)
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void getStudentById_shouldReturn200() {
        when(studentService.getStudentById(any()))
                .thenReturn(new StudentResponse(1, "Ivanov", "Ivan", "Ivanovich", 1, "STUDYING"));

        ResponseEntity<?> response = studentController.getStudentById(
                new GetStudentByIdRequest(1)
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void getStudentById_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentController.getStudentById(
                new GetStudentByIdRequest(0)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getStudentById_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentService.getStudentById(any()))
                .thenThrow(new IllegalArgumentException("Student not found"));

        ResponseEntity<?> response = studentController.getStudentById(
                new GetStudentByIdRequest(1)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getStudentById_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentService.getStudentById(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentController.getStudentById(
                new GetStudentByIdRequest(1)
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void addStudent_shouldReturn201() {
        when(studentService.addStudent(any()))
                .thenReturn(new StudentResponse(1, "Ivanov", "Ivan", "Ivanovich", 1, "STUDYING"));

        ResponseEntity<?> response = studentController.addStudent(
                new AddStudentRequest("Ivanov", "Ivan", "Ivanovich", 1, "STUDYING")
        );

        assertEquals(201, response.getStatus());
    }

    @Test
    void addStudent_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentController.addStudent(
                new AddStudentRequest("", "Ivan", "Ivanovich", 1, "STUDYING")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void addStudent_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentService.addStudent(any()))
                .thenThrow(new IllegalArgumentException("Student full name must be unique inside the group"));

        ResponseEntity<?> response = studentController.addStudent(
                new AddStudentRequest("Ivanov", "Ivan", "Ivanovich", 1, "STUDYING")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void addStudent_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentService.addStudent(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentController.addStudent(
                new AddStudentRequest("Ivanov", "Ivan", "Ivanovich", 1, "STUDYING")
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void editStudent_shouldReturn200() {
        when(studentService.editStudent(any()))
                .thenReturn(new StudentResponse(1, "Petrov", "Petr", "Petrovich", 1, "STUDYING"));

        ResponseEntity<?> response = studentController.editStudent(
                new EditStudentRequest(1, "Petrov", "Petr", "Petrovich", 1, "STUDYING")
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void editStudent_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentController.editStudent(
                new EditStudentRequest(0, "Petrov", "Petr", "Petrovich", 1, "STUDYING")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void editStudent_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentService.editStudent(any()))
                .thenThrow(new IllegalArgumentException("Student not found"));

        ResponseEntity<?> response = studentController.editStudent(
                new EditStudentRequest(1, "Petrov", "Petr", "Petrovich", 1, "STUDYING")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void editStudent_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentService.editStudent(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentController.editStudent(
                new EditStudentRequest(1, "Petrov", "Petr", "Petrovich", 1, "STUDYING")
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void deleteStudent_shouldReturn204() {
        doNothing().when(studentService).deleteStudent(any());

        ResponseEntity<?> response = studentController.deleteStudent(
                new DeleteStudentRequest(1)
        );

        assertEquals(204, response.getStatus());
    }

    @Test
    void deleteStudent_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentController.deleteStudent(
                new DeleteStudentRequest(0)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void deleteStudent_shouldReturn400_whenServiceThrowsIllegalArgument() {
        doThrow(new IllegalArgumentException("Student not found"))
                .when(studentService).deleteStudent(any());

        ResponseEntity<?> response = studentController.deleteStudent(
                new DeleteStudentRequest(1)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void deleteStudent_shouldReturn422_whenServiceThrowsUnexpectedException() {
        doThrow(new RuntimeException("Boom"))
                .when(studentService).deleteStudent(any());

        ResponseEntity<?> response = studentController.deleteStudent(
                new DeleteStudentRequest(1)
        );

        assertEquals(422, response.getStatus());
    }
}