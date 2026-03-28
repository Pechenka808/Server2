package com.attendance.repository;

import com.attendance.model.Student;

import java.util.List;

public interface StudentRepository {
    Integer add(Student student);

    void update(Student student);

    void deleteById(Integer id);

    Student getById(Integer id);

    List<Student> getAll();
}