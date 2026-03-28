package com.attendance.model;

import java.time.LocalDate;
import java.util.Objects;

public class Lesson {
    private final Integer id;
    private final Integer groupId;
    private final Integer teacherId;
    private final Integer subjectId;
    private final Integer lessonNumber;
    private final LocalDate date;

    public Lesson(
            Integer id,
            Integer groupId,
            Integer teacherId,
            Integer subjectId,
            Integer lessonNumber,
            LocalDate date
    ) {
        this.id = id;
        this.groupId = groupId;
        this.teacherId = teacherId;
        this.subjectId = subjectId;
        this.lessonNumber = lessonNumber;
        this.date = date;
    }

    public Integer getId() {
        return id;
    }

    public Integer getGroupId() {
        return groupId;
    }

    public Integer getTeacherId() {
        return teacherId;
    }

    public Integer getSubjectId() {
        return subjectId;
    }

    public Integer getLessonNumber() {
        return lessonNumber;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Lesson)) return false;
        Lesson lesson = (Lesson) o;
        return Objects.equals(id, lesson.id)
                && Objects.equals(groupId, lesson.groupId)
                && Objects.equals(teacherId, lesson.teacherId)
                && Objects.equals(subjectId, lesson.subjectId)
                && Objects.equals(lessonNumber, lesson.lessonNumber)
                && Objects.equals(date, lesson.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, groupId, teacherId, subjectId, lessonNumber, date);
    }
}