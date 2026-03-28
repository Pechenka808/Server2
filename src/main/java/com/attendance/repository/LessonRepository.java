package com.attendance.repository;

import com.attendance.model.Lesson;

import java.time.LocalDate;
import java.util.List;

public interface LessonRepository {
    Integer add(Lesson lesson);

    void update(Lesson lesson);

    void deleteById(Integer id);

    Lesson getById(Integer id);

    List<Lesson> getByTeacherIdAndDateRange(Integer teacherId, LocalDate startDate, LocalDate endDate);

    List<Lesson> getByGroupIdAndDateRange(Integer groupId, LocalDate startDate, LocalDate endDate);

    void deleteByTeacherId(Integer teacherId);

    void deleteByGroupId(Integer groupId);
}