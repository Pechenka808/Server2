package com.attendance.validation.request.teacher;

import com.attendance.dto.request.teacher.DeleteTeacherRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class DeleteTeacherRequestValidator implements RequestValidator<DeleteTeacherRequest> {
    @Override
    public List<String> validate(DeleteTeacherRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Teacher id must be positive");
        }

        return errors;
    }
}