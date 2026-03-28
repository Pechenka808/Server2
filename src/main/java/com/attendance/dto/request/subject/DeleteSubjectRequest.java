package com.attendance.dto.request.subject;

public class DeleteSubjectRequest {
    private final Integer id;

    public DeleteSubjectRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}