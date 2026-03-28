package com.attendance.validation.request.group;

import com.attendance.dto.request.group.AddStudentGroupRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.StringValidators;

import java.util.ArrayList;
import java.util.List;

public class AddStudentGroupRequestValidator implements RequestValidator<AddStudentGroupRequest> {
    @Override
    public List<String> validate(AddStudentGroupRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!StringValidators.isNotNullOrBlank(request.getName())) {
            errors.add("Group name must not be blank");
        } else if (!StringValidators.hasMaxLength(request.getName(), 100)) {
            errors.add("Group name must be at most 100 characters");
        }

        return errors;
    }
}