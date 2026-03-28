package com.attendance.dto.request.student;

public class GetStudentByIdRequest {
    private final Integer id;

    public GetStudentByIdRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}