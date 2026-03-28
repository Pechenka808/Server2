package com.attendance.validation.request.lesson;

import com.attendance.dto.request.lesson.GetLessonByIdRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class GetLessonByIdRequestValidator implements RequestValidator<GetLessonByIdRequest> {
    @Override
    public List<String> validate(GetLessonByIdRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Lesson id must be positive");
        }

        return errors;
    }
}