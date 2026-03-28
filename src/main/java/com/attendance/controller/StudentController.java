package com.attendance.controller;

import com.attendance.dto.request.student.AddStudentRequest;
import com.attendance.dto.request.student.DeleteStudentRequest;
import com.attendance.dto.request.student.EditStudentRequest;
import com.attendance.dto.request.student.GetStudentByIdRequest;
import com.attendance.dto.request.student.GetStudentsByGroupRequest;
import com.attendance.http.ResponseEntity;
import com.attendance.service.StudentService;
import com.attendance.validation.request.student.AddStudentRequestValidator;
import com.attendance.validation.request.student.DeleteStudentRequestValidator;
import com.attendance.validation.request.student.EditStudentRequestValidator;
import com.attendance.validation.request.student.GetStudentByIdRequestValidator;
import com.attendance.validation.request.student.GetStudentsByGroupRequestValidator;

import java.util.List;

public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public ResponseEntity<?> getStudentsByGroup(GetStudentsByGroupRequest request) {
        try {
            List<String> errors = new GetStudentsByGroupRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(studentService.getStudentsByGroup(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> getStudentById(GetStudentByIdRequest request) {
        try {
            List<String> errors = new GetStudentByIdRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(studentService.getStudentById(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> addStudent(AddStudentRequest request) {
        try {
            List<String> errors = new AddStudentRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(studentService.addStudent(request), 201);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> editStudent(EditStudentRequest request) {
        try {
            List<String> errors = new EditStudentRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(studentService.editStudent(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> deleteStudent(DeleteStudentRequest request) {
        try {
            List<String> errors = new DeleteStudentRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            studentService.deleteStudent(request);
            return new ResponseEntity<>(null, 204);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }
}