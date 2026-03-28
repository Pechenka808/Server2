package com.attendance.dto.request.teacher;

public class GetTeacherByIdRequest {
    private final Integer id;

    public GetTeacherByIdRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}