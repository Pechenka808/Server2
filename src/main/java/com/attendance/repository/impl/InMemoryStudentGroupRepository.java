package com.attendance.repository.impl;

import com.attendance.model.StudentGroup;
import com.attendance.repository.StudentGroupRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryStudentGroupRepository implements StudentGroupRepository {
    private final Map<Integer, StudentGroup> storage = new HashMap<>();
    private int nextId = 1;

    @Override
    public Integer add(StudentGroup group) {
        Integer id = nextId++;
        StudentGroup savedGroup = new StudentGroup(id, group.getName());
        storage.put(id, savedGroup);
        return id;
    }

    @Override
    public void update(StudentGroup group) {
        storage.put(group.getId(), group);
    }

    @Override
    public void deleteById(Integer id) {
        storage.remove(id);
    }

    @Override
    public StudentGroup getById(Integer id) {
        return storage.get(id);
    }

    @Override
    public List<StudentGroup> getAll() {
        return new ArrayList<>(storage.values());
    }
}