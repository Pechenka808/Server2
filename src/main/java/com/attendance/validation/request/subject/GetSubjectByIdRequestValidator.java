package com.attendance.validation.request.subject;

import com.attendance.dto.request.subject.GetSubjectByIdRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class GetSubjectByIdRequestValidator implements RequestValidator<GetSubjectByIdRequest> {
    @Override
    public List<String> validate(GetSubjectByIdRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Subject id must be positive");
        }

        return errors;
    }
}