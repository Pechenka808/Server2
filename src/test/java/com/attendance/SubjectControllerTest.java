package com.attendance;

import com.attendance.controller.SubjectController;
import com.attendance.dto.request.subject.AddSubjectRequest;
import com.attendance.dto.request.subject.DeleteSubjectRequest;
import com.attendance.dto.request.subject.EditSubjectRequest;
import com.attendance.dto.request.subject.GetSubjectByIdRequest;
import com.attendance.dto.request.subject.GetSubjectsRequest;
import com.attendance.dto.response.SubjectResponse;
import com.attendance.http.ResponseEntity;
import com.attendance.service.SubjectService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class SubjectControllerTest {
    private SubjectService subjectService;
    private SubjectController subjectController;

    @BeforeEach
    void setUp() {
        subjectService = mock(SubjectService.class);
        subjectController = new SubjectController(subjectService);
    }

    @Test
    void getSubjects_shouldReturn200() {
        when(subjectService.getSubjects(any()))
                .thenReturn(List.of(new SubjectResponse(1, "Math")));

        ResponseEntity<?> response = subjectController.getSubjects(new GetSubjectsRequest());

        assertEquals(200, response.getStatus());
    }

    @Test
    void getSubjectById_shouldReturn200() {
        when(subjectService.getSubjectById(any()))
                .thenReturn(new SubjectResponse(1, "Math"));

        ResponseEntity<?> response = subjectController.getSubjectById(new GetSubjectByIdRequest(1));

        assertEquals(200, response.getStatus());
    }

    @Test
    void getSubjectById_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = subjectController.getSubjectById(new GetSubjectByIdRequest(-1));

        assertEquals(400, response.getStatus());
    }

    @Test
    void addSubject_shouldReturn201() {
        when(subjectService.addSubject(any()))
                .thenReturn(new SubjectResponse(1, "Math"));

        ResponseEntity<?> response = subjectController.addSubject(new AddSubjectRequest("Math"));

        assertEquals(201, response.getStatus());
    }

    @Test
    void addSubject_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = subjectController.addSubject(new AddSubjectRequest(""));

        assertEquals(400, response.getStatus());
    }

    @Test
    void editSubject_shouldReturn200() {
        when(subjectService.editSubject(any()))
                .thenReturn(new SubjectResponse(1, "Physics"));

        ResponseEntity<?> response = subjectController.editSubject(
                new EditSubjectRequest(1, "Physics")
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void deleteSubject_shouldReturn204() {
        doNothing().when(subjectService).deleteSubject(any());

        ResponseEntity<?> response = subjectController.deleteSubject(new DeleteSubjectRequest(1));

        assertEquals(204, response.getStatus());
    }

    @Test
    void serviceIllegalArgument_shouldReturn400() {
        when(subjectService.addSubject(any()))
                .thenThrow(new IllegalArgumentException("Duplicate subject"));

        ResponseEntity<?> response = subjectController.addSubject(new AddSubjectRequest("Math"));

        assertEquals(400, response.getStatus());
    }

    @Test
    void serviceUnexpectedException_shouldReturn422() {
        when(subjectService.addSubject(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = subjectController.addSubject(new AddSubjectRequest("Math"));

        assertEquals(422, response.getStatus());
    }
}