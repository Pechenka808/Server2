package com.attendance.repository;

import com.attendance.model.Subject;

import java.util.List;

public interface SubjectRepository {
    Integer add(Subject subject);

    void update(Subject subject);

    void deleteById(Integer id);

    Subject getById(Integer id);

    List<Subject> getAll();
}