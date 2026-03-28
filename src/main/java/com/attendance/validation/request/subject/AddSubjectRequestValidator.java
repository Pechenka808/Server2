package com.attendance.validation.request.subject;

import com.attendance.dto.request.subject.AddSubjectRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.StringValidators;

import java.util.ArrayList;
import java.util.List;

public class AddSubjectRequestValidator implements RequestValidator<AddSubjectRequest> {
    @Override
    public List<String> validate(AddSubjectRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!StringValidators.isNotNullOrBlank(request.getName())) {
            errors.add("Subject name must not be blank");
        } else if (!StringValidators.hasMaxLength(request.getName(), 200)) {
            errors.add("Subject name must be at most 200 characters");
        }

        return errors;
    }
}