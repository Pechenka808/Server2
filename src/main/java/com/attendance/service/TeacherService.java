package com.attendance.service;

import com.attendance.dto.request.teacher.AddTeacherRequest;
import com.attendance.dto.request.teacher.DeleteTeacherRequest;
import com.attendance.dto.request.teacher.EditTeacherRequest;
import com.attendance.dto.request.teacher.GetTeacherByIdRequest;
import com.attendance.dto.request.teacher.GetTeachersRequest;
import com.attendance.dto.response.TeacherResponse;

import java.util.List;

public interface TeacherService {
    List<TeacherResponse> getTeachers(GetTeachersRequest request);

    TeacherResponse getTeacherById(GetTeacherByIdRequest request);

    TeacherResponse addTeacher(AddTeacherRequest request);

    TeacherResponse editTeacher(EditTeacherRequest request);

    void deleteTeacher(DeleteTeacherRequest request);
}