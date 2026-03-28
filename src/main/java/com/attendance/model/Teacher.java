package com.attendance.model;

import java.util.Objects;

public class Teacher {
    private final Integer id;
    private final String lastName;
    private final String firstName;
    private final String middleName;
    private final TeacherStatus status;

    public Teacher(
            Integer id,
            String lastName,
            String firstName,
            String middleName,
            TeacherStatus status
    ) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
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

    public TeacherStatus getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Teacher)) return false;
        Teacher teacher = (Teacher) o;
        return Objects.equals(id, teacher.id)
                && Objects.equals(lastName, teacher.lastName)
                && Objects.equals(firstName, teacher.firstName)
                && Objects.equals(middleName, teacher.middleName)
                && status == teacher.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, lastName, firstName, middleName, status);
    }
}