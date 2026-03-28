package com.attendance;

import com.attendance.controller.LessonController;
import com.attendance.controller.StudentController;
import com.attendance.controller.StudentGroupController;
import com.attendance.controller.SubjectController;
import com.attendance.controller.TeacherController;
import com.attendance.dto.request.group.GetStudentGroupsRequest;
import com.attendance.dto.request.lesson.GetLessonByIdRequest;
import com.attendance.dto.request.student.GetStudentByIdRequest;
import com.attendance.dto.request.subject.GetSubjectsRequest;
import com.attendance.dto.request.teacher.GetTeachersRequest;
import com.attendance.dto.response.LessonDetailsResponse;
import com.attendance.dto.response.StudentResponse;
import com.attendance.http.ResponseEntity;
import com.attendance.server.Server;
import com.attendance.service.LessonService;
import com.attendance.service.StudentGroupService;
import com.attendance.service.StudentService;
import com.attendance.service.SubjectService;
import com.attendance.service.TeacherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ServerTest {
    private StudentGroupController studentGroupController;
    private StudentController studentController;
    private TeacherController teacherController;
    private SubjectController subjectController;
    private LessonController lessonController;

    private StudentGroupService studentGroupService;
    private StudentService studentService;
    private TeacherService teacherService;
    private SubjectService subjectService;
    private LessonService lessonService;

    private Server server;

    @BeforeEach
    void setUp() {
        studentGroupService = mock(StudentGroupService.class);
        studentService = mock(StudentService.class);
        teacherService = mock(TeacherService.class);
        subjectService = mock(SubjectService.class);
        lessonService = mock(LessonService.class);

        studentGroupController = new StudentGroupController(studentGroupService);
        studentController = new StudentController(studentService);
        teacherController = new TeacherController(teacherService);
        subjectController = new SubjectController(subjectService);
        lessonController = new LessonController(lessonService);

        server = new Server(
                studentGroupController,
                studentController,
                teacherController,
                subjectController,
                lessonController
        );
    }

    @Test
    void execute_shouldRouteToStudentGroupsController() {
        when(studentGroupService.getStudentGroups(any()))
                .thenReturn(List.of());

        ResponseEntity<?> actual = server.execute("/getStudentGroups", new GetStudentGroupsRequest());

        assertEquals(200, actual.getStatus());
    }

    @Test
    void execute_shouldRouteToStudentController() {
        when(studentService.getStudentById(any()))
                .thenReturn(new StudentResponse(1, "Ivanov", "Ivan", "Ivanovich", 1, "STUDYING"));

        ResponseEntity<?> actual = server.execute("/getStudentById", new GetStudentByIdRequest(1));

        assertEquals(200, actual.getStatus());
    }

    @Test
    void execute_shouldRouteToTeacherController() {
        when(teacherService.getTeachers(any()))
                .thenReturn(List.of());

        ResponseEntity<?> actual = server.execute("/getTeachers", new GetTeachersRequest());

        assertEquals(200, actual.getStatus());
    }

    @Test
    void execute_shouldRouteToSubjectController() {
        when(subjectService.getSubjects(any()))
                .thenReturn(List.of());

        ResponseEntity<?> actual = server.execute("/getSubjects", new GetSubjectsRequest());

        assertEquals(200, actual.getStatus());
    }

    @Test
    void execute_shouldRouteToLessonController() {
        when(lessonService.getLessonById(any()))
                .thenReturn(new LessonDetailsResponse(
                        1,
                        1,
                        1,
                        1,
                        2,
                        "2025-06-01",
                        List.of()
                ));

        ResponseEntity<?> actual = server.execute("/getLessonById", new GetLessonByIdRequest(1));

        assertEquals(200, actual.getStatus());
    }

    @Test
    void execute_shouldReturn400_whenUnknownEndpoint() {
        ResponseEntity<?> actual = server.execute("/unknown", new Object());

        assertEquals(400, actual.getStatus());
    }

    @Test
    void execute_shouldReturn400_whenInvalidRequestType() {
        ResponseEntity<?> actual = server.execute("/getStudentById", new GetTeachersRequest());

        assertEquals(400, actual.getStatus());
    }
}