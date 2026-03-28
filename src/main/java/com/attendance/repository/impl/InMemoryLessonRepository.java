package com.attendance.repository.impl;

import com.attendance.model.Lesson;
import com.attendance.repository.LessonRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryLessonRepository implements LessonRepository {
    private final Map<Integer, Lesson> storage = new HashMap<>();
    private int nextId = 1;

    @Override
    public Integer add(Lesson lesson) {
        Integer id = nextId++;
        Lesson savedLesson = new Lesson(
                id,
                lesson.getGroupId(),
                lesson.getTeacherId(),
                lesson.getSubjectId(),
                lesson.getLessonNumber(),
                lesson.getDate()
        );
        storage.put(id, savedLesson);
        return id;
    }

    @Override
    public void update(Lesson lesson) {
        storage.put(lesson.getId(), lesson);
    }

    @Override
    public void deleteById(Integer id) {
        storage.remove(id);
    }

    @Override
    public Lesson getById(Integer id) {
        return storage.get(id);
    }

    @Override
    public List<Lesson> getByTeacherIdAndDateRange(Integer teacherId, LocalDate startDate, LocalDate endDate) {
        List<Lesson> result = new ArrayList<>();

        for (Lesson lesson : storage.values()) {
            boolean sameTeacher = lesson.getTeacherId().equals(teacherId);
            boolean inRange = !lesson.getDate().isBefore(startDate) && !lesson.getDate().isAfter(endDate);

            if (sameTeacher && inRange) {
                result.add(lesson);
            }
        }

        return result;
    }

    @Override
    public List<Lesson> getByGroupIdAndDateRange(Integer groupId, LocalDate startDate, LocalDate endDate) {
        List<Lesson> result = new ArrayList<>();

        for (Lesson lesson : storage.values()) {
            boolean sameGroup = lesson.getGroupId().equals(groupId);
            boolean inRange = !lesson.getDate().isBefore(startDate) && !lesson.getDate().isAfter(endDate);

            if (sameGroup && inRange) {
                result.add(lesson);
            }
        }

        return result;
    }

    @Override
    public void deleteByTeacherId(Integer teacherId) {
        List<Integer> idsToDelete = new ArrayList<>();

        for (Map.Entry<Integer, Lesson> entry : storage.entrySet()) {
            if (entry.getValue().getTeacherId().equals(teacherId)) {
                idsToDelete.add(entry.getKey());
            }
        }

        for (Integer id : idsToDelete) {
            storage.remove(id);
        }
    }

    @Override
    public void deleteByGroupId(Integer groupId) {
        List<Integer> idsToDelete = new ArrayList<>();

        for (Map.Entry<Integer, Lesson> entry : storage.entrySet()) {
            if (entry.getValue().getGroupId().equals(groupId)) {
                idsToDelete.add(entry.getKey());
            }
        }

        for (Integer id : idsToDelete) {
            storage.remove(id);
        }
    }
}