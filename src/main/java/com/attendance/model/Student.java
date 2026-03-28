package com.attendance.model;

import java.util.Objects;

public class Student {
    private final Integer id;
    private final String lastName;
    private final String firstName;
    private final String middleName;
    private final Integer groupId;
    private final StudentStatus status;

    public Student(
            Integer id,
            String lastName,
            String firstName,
            String middleName,
            Integer groupId,
            StudentStatus status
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

    public StudentStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id)
                && Objects.equals(lastName, student.lastName)
                && Objects.equals(firstName, student.firstName)
                && Objects.equals(middleName, student.middleName)
                && Objects.equals(groupId, student.groupId)
                && status == student.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, lastName, firstName, middleName, groupId, status);
    }
}