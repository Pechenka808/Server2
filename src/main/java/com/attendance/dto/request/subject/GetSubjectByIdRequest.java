package com.attendance.dto.request.subject;

public class GetSubjectByIdRequest {
    private final Integer id;

    public GetSubjectByIdRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}