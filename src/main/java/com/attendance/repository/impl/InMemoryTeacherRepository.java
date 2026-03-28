package com.attendance.repository.impl;

import com.attendance.model.Teacher;
import com.attendance.repository.TeacherRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryTeacherRepository implements TeacherRepository {
    private final Map<Integer, Teacher> storage = new HashMap<>();
    private int nextId = 1;

    @Override
    public Integer add(Teacher teacher) {
        Integer id = nextId++;
        Teacher savedTeacher = new Teacher(
                id,
                teacher.getLastName(),
                teacher.getFirstName(),
                teacher.getMiddleName(),
                teacher.getStatus()
        );
        storage.put(id, savedTeacher);
        return id;
    }

    @Override
    public void update(Teacher teacher) {
        storage.put(teacher.getId(), teacher);
    }

    @Override
    public void deleteById(Integer id) {
        storage.remove(id);
    }

    @Override
    public Teacher getById(Integer id) {
        return storage.get(id);
    }

    @Override
    public List<Teacher> getAll() {
        return new ArrayList<>(storage.values());
    }
}