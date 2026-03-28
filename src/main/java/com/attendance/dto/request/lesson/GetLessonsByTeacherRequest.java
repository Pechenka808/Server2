package com.attendance.dto.request.lesson;

public class GetLessonsByTeacherRequest {
    private final String startDate;
    private final String endDate;
    private final Integer teacherId;

    public GetLessonsByTeacherRequest(String startDate, String endDate, Integer teacherId) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.teacherId = teacherId;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public Integer getTeacherId() {
        return teacherId;
    }
}