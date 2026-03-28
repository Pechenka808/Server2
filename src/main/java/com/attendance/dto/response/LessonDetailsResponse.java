package com.attendance.dto.response;

import java.util.List;

public class LessonDetailsResponse {
    private final Integer id;
    private final Integer groupId;
    private final Integer teacherId;
    private final Integer subjectId;
    private final Integer lessonNumber;
    private final String date;
    private final List<Integer> presentStudentIds;

    public LessonDetailsResponse(Integer id,
                                 Integer groupId,
                                 Integer teacherId,
                                 Integer subjectId,
                                 Integer lessonNumber,
                                 String date,
                                 List<Integer> presentStudentIds) {
        this.id = id;
        this.groupId = groupId;
        this.teacherId = teacherId;
        this.subjectId = subjectId;
        this.lessonNumber = lessonNumber;
        this.date = date;
        this.presentStudentIds = presentStudentIds;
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

    public String getDate() {
        return date;
    }

    public List<Integer> getPresentStudentIds() {
        return presentStudentIds;
    }
}