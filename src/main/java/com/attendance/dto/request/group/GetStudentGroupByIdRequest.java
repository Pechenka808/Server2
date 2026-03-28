package com.attendance.dto.request.group;

public class GetStudentGroupByIdRequest {
    private final Integer id;

    public GetStudentGroupByIdRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}