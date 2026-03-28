package com.attendance.dto.request.student;

public class GetStudentsByGroupRequest {
    private final Integer id;

    public GetStudentsByGroupRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}