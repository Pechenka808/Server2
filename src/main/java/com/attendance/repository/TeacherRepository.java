package com.attendance.repository;

import com.attendance.model.Teacher;

import java.util.List;

public interface TeacherRepository {
    Integer add(Teacher teacher);

    void update(Teacher teacher);

    void deleteById(Integer id);

    Teacher getById(Integer id);

    List<Teacher> getAll();
}