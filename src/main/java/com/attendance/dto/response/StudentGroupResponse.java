package com.attendance.dto.response;

public class StudentGroupResponse {
    private final Integer id;
    private final String name;

    public StudentGroupResponse(Integer id, String name) {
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