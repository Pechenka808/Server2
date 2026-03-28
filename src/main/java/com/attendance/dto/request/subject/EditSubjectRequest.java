package com.attendance.dto.request.subject;

public class EditSubjectRequest {
    private final Integer id;
    private final String name;

    public EditSubjectRequest(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}