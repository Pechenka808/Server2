package com.attendance.repository;

import com.attendance.model.StudentGroup;

import java.util.List;

public interface StudentGroupRepository {
    Integer add(StudentGroup group);

    void update(StudentGroup group);

    void deleteById(Integer id);

    StudentGroup getById(Integer id);

    List<StudentGroup> getAll();
}