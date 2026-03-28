package com.attendance.repository.impl;

import com.attendance.model.Subject;
import com.attendance.repository.SubjectRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemorySubjectRepository implements SubjectRepository {
    private final Map<Integer, Subject> storage = new HashMap<>();
    private int nextId = 1;

    @Override
    public Integer add(Subject subject) {
        Integer id = nextId++;
        Subject savedSubject = new Subject(id, subject.getName());
        storage.put(id, savedSubject);
        return id;
    }

    @Override
    public void update(Subject subject) {
        storage.put(subject.getId(), subject);
    }

    @Override
    public void deleteById(Integer id) {
        storage.remove(id);
    }

    @Override
    public Subject getById(Integer id) {
        return storage.get(id);
    }

    @Override
    public List<Subject> getAll() {
        return new ArrayList<>(storage.values());
    }
}