package com.attendance.dto.response;

public class SubjectResponse {
    private final Integer id;
    private final String name;

    public SubjectResponse(Integer id, String name) {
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