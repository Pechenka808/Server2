package com.attendance.dto.request.lesson;

public class EditLessonRequest {
    private final Integer id;
    private final Integer groupId;
    private final Integer teacherId;
    private final Integer subjectId;
    private final Integer lessonNumber;
    private final String date;

    public EditLessonRequest(
            Integer id,
            Integer groupId,
            Integer teacherId,
            Integer subjectId,
            Integer lessonNumber,
            String date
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

    public String getDate() {
        return date;
    }
}