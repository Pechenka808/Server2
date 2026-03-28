package com.attendance.controller;

import com.attendance.dto.request.group.AddStudentGroupRequest;
import com.attendance.dto.request.group.DeleteStudentGroupRequest;
import com.attendance.dto.request.group.EditStudentGroupRequest;
import com.attendance.dto.request.group.GetStudentGroupByIdRequest;
import com.attendance.dto.request.group.GetStudentGroupsRequest;
import com.attendance.http.ResponseEntity;
import com.attendance.service.StudentGroupService;
import com.attendance.validation.request.group.AddStudentGroupRequestValidator;
import com.attendance.validation.request.group.DeleteStudentGroupRequestValidator;
import com.attendance.validation.request.group.EditStudentGroupRequestValidator;
import com.attendance.validation.request.group.GetStudentGroupByIdRequestValidator;

import java.util.List;

public class StudentGroupController {
    private final StudentGroupService studentGroupService;

    public StudentGroupController(StudentGroupService studentGroupService) {
        this.studentGroupService = studentGroupService;
    }

    public ResponseEntity<?> getStudentGroups(GetStudentGroupsRequest request) {
        try {
            return new ResponseEntity<>(studentGroupService.getStudentGroups(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> getStudentGroupById(GetStudentGroupByIdRequest request) {
        try {
            List<String> errors = new GetStudentGroupByIdRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(studentGroupService.getStudentGroupById(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> addStudentGroup(AddStudentGroupRequest request) {
        try {
            List<String> errors = new AddStudentGroupRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(studentGroupService.addStudentGroup(request), 201);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> editStudentGroup(EditStudentGroupRequest request) {
        try {
            List<String> errors = new EditStudentGroupRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(studentGroupService.editStudentGroup(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> deleteStudentGroup(DeleteStudentGroupRequest request) {
        try {
            List<String> errors = new DeleteStudentGroupRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            studentGroupService.deleteStudentGroup(request);
            return new ResponseEntity<>(null, 204);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }
}