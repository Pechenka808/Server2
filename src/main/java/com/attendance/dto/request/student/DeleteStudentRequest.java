package com.attendance.dto.request.student;

public class DeleteStudentRequest {
    private final Integer id;

    public DeleteStudentRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}