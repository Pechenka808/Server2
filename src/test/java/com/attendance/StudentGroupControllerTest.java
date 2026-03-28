package com.attendance;

import com.attendance.controller.StudentGroupController;
import com.attendance.dto.request.group.AddStudentGroupRequest;
import com.attendance.dto.request.group.DeleteStudentGroupRequest;
import com.attendance.dto.request.group.EditStudentGroupRequest;
import com.attendance.dto.request.group.GetStudentGroupByIdRequest;
import com.attendance.dto.request.group.GetStudentGroupsRequest;
import com.attendance.dto.response.StudentGroupResponse;
import com.attendance.http.ResponseEntity;
import com.attendance.service.StudentGroupService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class StudentGroupControllerTest {
    private StudentGroupService studentGroupService;
    private StudentGroupController studentGroupController;

    @BeforeEach
    void setUp() {
        studentGroupService = mock(StudentGroupService.class);
        studentGroupController = new StudentGroupController(studentGroupService);
    }

    @Test
    void getStudentGroups_shouldReturn200() {
        when(studentGroupService.getStudentGroups(any()))
                .thenReturn(List.of(
                        new StudentGroupResponse(1, "A-01")
                ));

        ResponseEntity<?> response = studentGroupController.getStudentGroups(
                new GetStudentGroupsRequest()
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void getStudentGroups_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentGroupService.getStudentGroups(any()))
                .thenThrow(new IllegalArgumentException("Bad request"));

        ResponseEntity<?> response = studentGroupController.getStudentGroups(
                new GetStudentGroupsRequest()
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getStudentGroups_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentGroupService.getStudentGroups(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentGroupController.getStudentGroups(
                new GetStudentGroupsRequest()
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void getStudentGroupById_shouldReturn200() {
        when(studentGroupService.getStudentGroupById(any()))
                .thenReturn(new StudentGroupResponse(1, "A-01"));

        ResponseEntity<?> response = studentGroupController.getStudentGroupById(
                new GetStudentGroupByIdRequest(1)
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void getStudentGroupById_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentGroupController.getStudentGroupById(
                new GetStudentGroupByIdRequest(0)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getStudentGroupById_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentGroupService.getStudentGroupById(any()))
                .thenThrow(new IllegalArgumentException("Student group not found"));

        ResponseEntity<?> response = studentGroupController.getStudentGroupById(
                new GetStudentGroupByIdRequest(1)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void getStudentGroupById_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentGroupService.getStudentGroupById(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentGroupController.getStudentGroupById(
                new GetStudentGroupByIdRequest(1)
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void addStudentGroup_shouldReturn201() {
        when(studentGroupService.addStudentGroup(any()))
                .thenReturn(new StudentGroupResponse(1, "A-01"));

        ResponseEntity<?> response = studentGroupController.addStudentGroup(
                new AddStudentGroupRequest("A-01")
        );

        assertEquals(201, response.getStatus());
    }

    @Test
    void addStudentGroup_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentGroupController.addStudentGroup(
                new AddStudentGroupRequest("")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void addStudentGroup_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentGroupService.addStudentGroup(any()))
                .thenThrow(new IllegalArgumentException("Student group name must be unique"));

        ResponseEntity<?> response = studentGroupController.addStudentGroup(
                new AddStudentGroupRequest("A-01")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void addStudentGroup_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentGroupService.addStudentGroup(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentGroupController.addStudentGroup(
                new AddStudentGroupRequest("A-01")
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void editStudentGroup_shouldReturn200() {
        when(studentGroupService.editStudentGroup(any()))
                .thenReturn(new StudentGroupResponse(1, "A-02"));

        ResponseEntity<?> response = studentGroupController.editStudentGroup(
                new EditStudentGroupRequest(1, "A-02")
        );

        assertEquals(200, response.getStatus());
    }

    @Test
    void editStudentGroup_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentGroupController.editStudentGroup(
                new EditStudentGroupRequest(0, "A-02")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void editStudentGroup_shouldReturn400_whenServiceThrowsIllegalArgument() {
        when(studentGroupService.editStudentGroup(any()))
                .thenThrow(new IllegalArgumentException("Student group not found"));

        ResponseEntity<?> response = studentGroupController.editStudentGroup(
                new EditStudentGroupRequest(1, "A-02")
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void editStudentGroup_shouldReturn422_whenServiceThrowsUnexpectedException() {
        when(studentGroupService.editStudentGroup(any()))
                .thenThrow(new RuntimeException("Boom"));

        ResponseEntity<?> response = studentGroupController.editStudentGroup(
                new EditStudentGroupRequest(1, "A-02")
        );

        assertEquals(422, response.getStatus());
    }

    @Test
    void deleteStudentGroup_shouldReturn204() {
        doNothing().when(studentGroupService).deleteStudentGroup(any());

        ResponseEntity<?> response = studentGroupController.deleteStudentGroup(
                new DeleteStudentGroupRequest(1)
        );

        assertEquals(204, response.getStatus());
    }

    @Test
    void deleteStudentGroup_shouldReturn400_whenInvalidRequest() {
        ResponseEntity<?> response = studentGroupController.deleteStudentGroup(
                new DeleteStudentGroupRequest(0)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void deleteStudentGroup_shouldReturn400_whenServiceThrowsIllegalArgument() {
        doThrow(new IllegalArgumentException("Student group not found"))
                .when(studentGroupService).deleteStudentGroup(any());

        ResponseEntity<?> response = studentGroupController.deleteStudentGroup(
                new DeleteStudentGroupRequest(1)
        );

        assertEquals(400, response.getStatus());
    }

    @Test
    void deleteStudentGroup_shouldReturn422_whenServiceThrowsUnexpectedException() {
        doThrow(new RuntimeException("Boom"))
                .when(studentGroupService).deleteStudentGroup(any());

        ResponseEntity<?> response = studentGroupController.deleteStudentGroup(
                new DeleteStudentGroupRequest(1)
        );

        assertEquals(422, response.getStatus());
    }
}