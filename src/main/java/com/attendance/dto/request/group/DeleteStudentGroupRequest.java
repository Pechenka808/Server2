package com.attendance.dto.request.group;

public class DeleteStudentGroupRequest {
    private final Integer id;

    public DeleteStudentGroupRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}