package com.attendance.service;

import com.attendance.dto.request.lesson.AddLessonRequest;
import com.attendance.dto.request.lesson.DeleteLessonRequest;
import com.attendance.dto.request.lesson.EditLessonRequest;
import com.attendance.dto.request.lesson.GetLessonByIdRequest;
import com.attendance.dto.request.lesson.GetLessonsByGroupRequest;
import com.attendance.dto.request.lesson.GetLessonsByTeacherRequest;
import com.attendance.dto.response.LessonDetailsResponse;
import com.attendance.dto.response.LessonResponse;

import java.util.List;

public interface LessonService {
    List<LessonResponse> getLessonsByGroup(GetLessonsByGroupRequest request);

    List<LessonResponse> getLessonsByTeacher(GetLessonsByTeacherRequest request);

    LessonDetailsResponse getLessonById(GetLessonByIdRequest request);

    LessonResponse addLesson(AddLessonRequest request);

    LessonResponse editLesson(EditLessonRequest request);

    void deleteLesson(DeleteLessonRequest request);
}