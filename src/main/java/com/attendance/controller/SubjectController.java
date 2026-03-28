package com.attendance.controller;

import com.attendance.dto.request.subject.AddSubjectRequest;
import com.attendance.dto.request.subject.DeleteSubjectRequest;
import com.attendance.dto.request.subject.EditSubjectRequest;
import com.attendance.dto.request.subject.GetSubjectByIdRequest;
import com.attendance.dto.request.subject.GetSubjectsRequest;
import com.attendance.http.ResponseEntity;
import com.attendance.service.SubjectService;
import com.attendance.validation.request.subject.AddSubjectRequestValidator;
import com.attendance.validation.request.subject.DeleteSubjectRequestValidator;
import com.attendance.validation.request.subject.EditSubjectRequestValidator;
import com.attendance.validation.request.subject.GetSubjectByIdRequestValidator;

import java.util.List;

public class SubjectController {
    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    public ResponseEntity<?> getSubjects(GetSubjectsRequest request) {
        try {
            return new ResponseEntity<>(subjectService.getSubjects(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> getSubjectById(GetSubjectByIdRequest request) {
        try {
            List<String> errors = new GetSubjectByIdRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(subjectService.getSubjectById(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> addSubject(AddSubjectRequest request) {
        try {
            List<String> errors = new AddSubjectRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(subjectService.addSubject(request), 201);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> editSubject(EditSubjectRequest request) {
        try {
            List<String> errors = new EditSubjectRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(subjectService.editSubject(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> deleteSubject(DeleteSubjectRequest request) {
        try {
            List<String> errors = new DeleteSubjectRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            subjectService.deleteSubject(request);
            return new ResponseEntity<>(null, 204);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }
}