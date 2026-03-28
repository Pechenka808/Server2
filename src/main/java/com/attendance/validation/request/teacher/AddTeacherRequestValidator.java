package com.attendance.validation.request.teacher;

import com.attendance.dto.request.teacher.AddTeacherRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.StringValidators;

import java.util.ArrayList;
import java.util.List;

public class AddTeacherRequestValidator implements RequestValidator<AddTeacherRequest> {
    @Override
    public List<String> validate(AddTeacherRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!StringValidators.isNotNullOrBlank(request.getLastName())) {
            errors.add("Last name must not be blank");
        } else if (!StringValidators.containsOnlyLettersSpacesHyphen(request.getLastName())) {
            errors.add("Last name contains invalid characters");
        }

        if (!StringValidators.isNotNullOrBlank(request.getFirstName())) {
            errors.add("First name must not be blank");
        } else if (!StringValidators.containsOnlyLettersSpacesHyphen(request.getFirstName())) {
            errors.add("First name contains invalid characters");
        }

        if (!StringValidators.isNotNullOrBlank(request.getMiddleName())) {
            errors.add("Middle name must not be blank");
        } else if (!StringValidators.containsOnlyLettersSpacesHyphen(request.getMiddleName())) {
            errors.add("Middle name contains invalid characters");
        }

        if (!StringValidators.isValidTeacherStatus(request.getStatus())) {
            errors.add("Teacher status is invalid");
        }

        return errors;
    }
}