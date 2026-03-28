package com.attendance.dto.request.lesson;

public class DeleteLessonRequest {
    private final Integer id;

    public DeleteLessonRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}