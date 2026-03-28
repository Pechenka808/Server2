package com.attendance.dto.request.student;

public class EditStudentRequest {
    private final Integer id;
    private final String lastName;
    private final String firstName;
    private final String middleName;
    private final Integer groupId;
    private final String status;

    public EditStudentRequest(
            Integer id,
            String lastName,
            String firstName,
            String middleName,
            Integer groupId,
            String status
    ) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.groupId = groupId;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public Integer getGroupId() {
        return groupId;
    }

    public String getStatus() {
        return status;
    }
}