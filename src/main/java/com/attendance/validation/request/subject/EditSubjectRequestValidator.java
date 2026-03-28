package com.attendance.validation.request.subject;

import com.attendance.dto.request.subject.EditSubjectRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;
import com.attendance.validation.primitive.StringValidators;

import java.util.ArrayList;
import java.util.List;

public class EditSubjectRequestValidator implements RequestValidator<EditSubjectRequest> {
    @Override
    public List<String> validate(EditSubjectRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Subject id must be positive");
        }

        if (!StringValidators.isNotNullOrBlank(request.getName())) {
            errors.add("Subject name must not be blank");
        } else if (!StringValidators.hasMaxLength(request.getName(), 200)) {
            errors.add("Subject name must be at most 200 characters");
        }

        return errors;
    }
}