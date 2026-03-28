package com.attendance.repository.impl;

import com.attendance.model.Student;
import com.attendance.repository.StudentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryStudentRepository implements StudentRepository {
    private final Map<Integer, Student> storage = new HashMap<>();
    private int nextId = 1;

    @Override
    public Integer add(Student student) {
        Integer id = nextId++;
        Student savedStudent = new Student(
                id,
                student.getLastName(),
                student.getFirstName(),
                student.getMiddleName(),
                student.getGroupId(),
                student.getStatus()
        );
        storage.put(id, savedStudent);
        return id;
    }

    @Override
    public void update(Student student) {
        storage.put(student.getId(), student);
    }

    @Override
    public void deleteById(Integer id) {
        storage.remove(id);
    }

    @Override
    public Student getById(Integer id) {
        return storage.get(id);
    }

    @Override
    public List<Student> getAll() {
        return new ArrayList<>(storage.values());
    }
}