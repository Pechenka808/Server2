package com.attendance.controller;

import com.attendance.dto.request.teacher.AddTeacherRequest;
import com.attendance.dto.request.teacher.DeleteTeacherRequest;
import com.attendance.dto.request.teacher.EditTeacherRequest;
import com.attendance.dto.request.teacher.GetTeacherByIdRequest;
import com.attendance.dto.request.teacher.GetTeachersRequest;
import com.attendance.http.ResponseEntity;
import com.attendance.service.TeacherService;
import com.attendance.validation.request.teacher.AddTeacherRequestValidator;
import com.attendance.validation.request.teacher.DeleteTeacherRequestValidator;
import com.attendance.validation.request.teacher.EditTeacherRequestValidator;
import com.attendance.validation.request.teacher.GetTeacherByIdRequestValidator;

import java.util.List;

public class TeacherController {
    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    public ResponseEntity<?> getTeachers(GetTeachersRequest request) {
        try {
            return new ResponseEntity<>(teacherService.getTeachers(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> getTeacherById(GetTeacherByIdRequest request) {
        try {
            List<String> errors = new GetTeacherByIdRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(teacherService.getTeacherById(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> addTeacher(AddTeacherRequest request) {
        try {
            List<String> errors = new AddTeacherRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(teacherService.addTeacher(request), 201);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> editTeacher(EditTeacherRequest request) {
        try {
            List<String> errors = new EditTeacherRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(teacherService.editTeacher(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> deleteTeacher(DeleteTeacherRequest request) {
        try {
            List<String> errors = new DeleteTeacherRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            teacherService.deleteTeacher(request);
            return new ResponseEntity<>(null, 204);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }
}