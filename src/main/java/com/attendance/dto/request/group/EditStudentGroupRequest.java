package com.attendance.dto.request.group;

public class EditStudentGroupRequest {
    private final Integer id;
    private final String name;

    public EditStudentGroupRequest(Integer id, String name) {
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