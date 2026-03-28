package com.attendance.validation.request.group;

import com.attendance.dto.request.group.GetStudentGroupByIdRequest;
import com.attendance.validation.RequestValidator;
import com.attendance.validation.primitive.NumberValidators;

import java.util.ArrayList;
import java.util.List;

public class GetStudentGroupByIdRequestValidator implements RequestValidator<GetStudentGroupByIdRequest> {
    @Override
    public List<String> validate(GetStudentGroupByIdRequest request) {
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