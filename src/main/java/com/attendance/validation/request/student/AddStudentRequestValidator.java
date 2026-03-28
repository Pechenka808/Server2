package com.attendance.validation.request.student;

import com.attendance.dto.request.student.AddStudentRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;
import com.attendance.validation.primitive.StringValidators;

import java.util.ArrayList;
import java.util.List;

public class AddStudentRequestValidator implements RequestValidator<AddStudentRequest> {
    @Override
    public List<String> validate(AddStudentRequest request) {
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

        if (!NumberValidators.isPositive(request.getGroupId())) {
            errors.add("Group id must be positive");
        }

        if (!StringValidators.isValidStudentStatus(request.getStatus())) {
            errors.add("Student status is invalid");
        }

        return errors;
    }
}