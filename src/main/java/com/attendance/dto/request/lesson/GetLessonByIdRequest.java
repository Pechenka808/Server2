package com.attendance.dto.request.lesson;

public class GetLessonByIdRequest {
    private final Integer id;

    public GetLessonByIdRequest(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}