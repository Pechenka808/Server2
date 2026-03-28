package com.attendance.validation.request.lesson;

import com.attendance.dto.request.lesson.GetLessonsByTeacherRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.DateValidators;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class GetLessonsByTeacherRequestValidator implements RequestValidator<GetLessonsByTeacherRequest> {
    @Override
    public List<String> validate(GetLessonsByTeacherRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!DateValidators.isValidIsoDate(request.getStartDate())) {
            errors.add("Start date must be in ISO format yyyy-MM-dd");
        }

        if (!DateValidators.isValidIsoDate(request.getEndDate())) {
            errors.add("End date must be in ISO format yyyy-MM-dd");
        }

        if (DateValidators.isValidIsoDate(request.getStartDate())
                && DateValidators.isValidIsoDate(request.getEndDate())
                && !DateValidators.isStartDateBeforeOrEqualEndDate(request.getStartDate(), request.getEndDate())) {
            errors.add("Start date must be before or equal to end date");
        }

        if (!NumberValidators.isPositive(request.getTeacherId())) {
            errors.add("Teacher id must be positive");
        }

        return errors;
    }
}