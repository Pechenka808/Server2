package com.attendance.dto.request.teacher;

public class AddTeacherRequest {
    private final String lastName;
    private final String firstName;
    private final String middleName;
    private final String status;

    public AddTeacherRequest(
            String lastName,
            String firstName,
            String middleName,
            String status
    ) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.status = status;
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

    public String getStatus() {
        return status;
    }
}