package com.attendance.repository.impl;

import com.attendance.model.Attendance;
import com.attendance.repository.AttendanceRepository;

import java.util.HashMap;
import java.util.Map;

public class InMemoryAttendanceRepository implements AttendanceRepository {
    private final Map<Integer, Attendance> storage = new HashMap<>();

    @Override
    public void addByLessonId(Integer lessonId, Attendance attendance) {
        Attendance savedAttendance = new Attendance(
                lessonId,
                attendance.getPresentStudentIds()
        );
        storage.put(lessonId, savedAttendance);
    }

    @Override
    public void deleteByLessonId(Integer lessonId) {
        storage.remove(lessonId);
    }

    @Override
    public Attendance getByLessonId(Integer lessonId) {
        return storage.get(lessonId);
    }
}