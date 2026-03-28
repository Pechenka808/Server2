package com.attendance.dto.request.teacher;

public class DeleteTeacherRequest {
    private final Integer id;

    public DeleteTeacherRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}