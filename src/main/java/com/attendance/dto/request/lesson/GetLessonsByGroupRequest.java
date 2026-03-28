package com.attendance.dto.request.lesson;

public class GetLessonsByGroupRequest {
    private final String startDate;
    private final String endDate;
    private final Integer groupId;

    public GetLessonsByGroupRequest(String startDate, String endDate, Integer groupId) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.groupId = groupId;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public Integer getGroupId() {
        return groupId;
    }
}