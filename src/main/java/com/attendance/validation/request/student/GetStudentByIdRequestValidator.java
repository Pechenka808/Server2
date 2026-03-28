package com.attendance.validation.request.student;

import com.attendance.dto.request.student.GetStudentByIdRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class GetStudentByIdRequestValidator implements RequestValidator<GetStudentByIdRequest> {
    @Override
    public List<String> validate(GetStudentByIdRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Student id must be positive");
        }

        return errors;
    }
}