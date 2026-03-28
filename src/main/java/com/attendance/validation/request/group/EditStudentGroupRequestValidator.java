package com.attendance.validation.request.group;

import com.attendance.dto.request.group.EditStudentGroupRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;
import com.attendance.validation.primitive.StringValidators;

import java.util.ArrayList;
import java.util.List;

public class EditStudentGroupRequestValidator implements RequestValidator<EditStudentGroupRequest> {
    @Override
    public List<String> validate(EditStudentGroupRequest request) {
        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Request must not be null");
            return errors;
        }

        if (!NumberValidators.isPositive(request.getId())) {
            errors.add("Group id must be positive");
        }

        if (!StringValidators.isNotNullOrBlank(request.getName())) {
            errors.add("Group name must not be blank");
        } else if (!StringValidators.hasMaxLength(request.getName(), 100)) {
            errors.add("Group name must be at most 100 characters");
        }

        return errors;
    }
}