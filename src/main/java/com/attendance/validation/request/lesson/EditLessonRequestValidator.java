package com.attendance.validation.request.lesson;

import com.attendance.dto.request.lesson.EditLessonRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.DateValidators;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class EditLessonRequestValidator implements RequestValidator<EditLessonRequest> {
    @Override
    public List<String> validate(EditLessonRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Lesson id must be positive");
        }

        if (!NumberValidators.isPositive(request.getGroupId())) {
            errors.add("Group id must be positive");
        }

        if (!NumberValidators.isPositive(request.getTeacherId())) {
            errors.add("Teacher id must be positive");
        }

        if (!NumberValidators.isPositive(request.getSubjectId())) {
            errors.add("Subject id must be positive");
        }

        if (!NumberValidators.isInRange(request.getLessonNumber(), 0, 6)) {
            errors.add("Lesson number must be in range from 0 to 6");
        }

        if (!DateValidators.isValidIsoDate(request.getDate())) {
            errors.add("Date must be in ISO format yyyy-MM-dd");
        }

        return errors;
    }
}