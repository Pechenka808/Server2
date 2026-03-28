package com.attendance.repository;

import com.attendance.model.Attendance;

public interface AttendanceRepository {
    void addByLessonId(Integer lessonId, Attendance attendance);

    void deleteByLessonId(Integer lessonId);

    Attendance getByLessonId(Integer lessonId);
}