package com.attendance.controller;

import com.attendance.dto.request.lesson.AddLessonRequest;
import com.attendance.dto.request.lesson.DeleteLessonRequest;
import com.attendance.dto.request.lesson.EditLessonRequest;
import com.attendance.dto.request.lesson.GetLessonByIdRequest;
import com.attendance.dto.request.lesson.GetLessonsByGroupRequest;
import com.attendance.dto.request.lesson.GetLessonsByTeacherRequest;
import com.attendance.http.ResponseEntity;
import com.attendance.service.LessonService;
import com.attendance.validation.request.lesson.AddLessonRequestValidator;
import com.attendance.validation.request.lesson.DeleteLessonRequestValidator;
import com.attendance.validation.request.lesson.EditLessonRequestValidator;
import com.attendance.validation.request.lesson.GetLessonByIdRequestValidator;
import com.attendance.validation.request.lesson.GetLessonsByGroupRequestValidator;
import com.attendance.validation.request.lesson.GetLessonsByTeacherRequestValidator;

import java.util.List;

public class LessonController {
    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    public ResponseEntity<?> getLessonsByGroup(GetLessonsByGroupRequest request) {
        try {
            List<String> errors = new GetLessonsByGroupRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(lessonService.getLessonsByGroup(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> getLessonsByTeacher(GetLessonsByTeacherRequest request) {
        try {
            List<String> errors = new GetLessonsByTeacherRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(lessonService.getLessonsByTeacher(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> getLessonById(GetLessonByIdRequest request) {
        try {
            List<String> errors = new GetLessonByIdRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(lessonService.getLessonById(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> addLesson(AddLessonRequest request) {
        try {
            List<String> errors = new AddLessonRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(lessonService.addLesson(request), 201);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> editLesson(EditLessonRequest request) {
        try {
            List<String> errors = new EditLessonRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            return new ResponseEntity<>(lessonService.editLesson(request), 200);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }

    public ResponseEntity<?> deleteLesson(DeleteLessonRequest request) {
        try {
            List<String> errors = new DeleteLessonRequestValidator().validate(request);
            if (!errors.isEmpty()) {
                return new ResponseEntity<>(errors, 400);
            }

            lessonService.deleteLesson(request);
            return new ResponseEntity<>(null, 204);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(List.of(e.getMessage()), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }
}