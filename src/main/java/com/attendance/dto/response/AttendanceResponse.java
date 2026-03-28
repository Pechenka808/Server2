package com.attendance.dto.response;

import java.util.List;

public class AttendanceResponse {
    private final Integer lessonId;
    private final List<Integer> presentStudentIds;

    public AttendanceResponse(Integer lessonId, List<Integer> presentStudentIds) {
        this.lessonId = lessonId;
        this.presentStudentIds = presentStudentIds;
    }

    public Integer getLessonId() {
        return lessonId;
    }

    public List<Integer> getPresentStudentIds() {
        return presentStudentIds;
    }
}