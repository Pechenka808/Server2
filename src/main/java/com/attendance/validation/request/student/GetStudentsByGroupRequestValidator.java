package com.attendance.validation.request.student;

import com.attendance.dto.request.student.GetStudentsByGroupRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class GetStudentsByGroupRequestValidator implements RequestValidator<GetStudentsByGroupRequest> {
    @Override
    public List<String> validate(GetStudentsByGroupRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Group id must be positive");
        }

        return errors;
    }
}