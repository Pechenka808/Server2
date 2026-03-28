package com.attendance.model;

import java.util.List;
import java.util.Objects;

public class Attendance {
    private final Integer lessonId;
    private final List<Integer> presentStudentIds;

    public Attendance(Integer lessonId, List<Integer> presentStudentIds) {
        this.lessonId = lessonId;
        this.presentStudentIds = presentStudentIds;
    }

    public Integer getLessonId() {
        return lessonId;
    }

    public List<Integer> getPresentStudentIds() {
        return presentStudentIds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Attendance)) return false;
        Attendance that = (Attendance) o;
        return Objects.equals(lessonId, that.lessonId)
                && Objects.equals(presentStudentIds, that.presentStudentIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lessonId, presentStudentIds);
    }
}