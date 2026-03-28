package com.attendance.service;

import com.attendance.dto.request.student.AddStudentRequest;
import com.attendance.dto.request.student.DeleteStudentRequest;
import com.attendance.dto.request.student.EditStudentRequest;
import com.attendance.dto.request.student.GetStudentByIdRequest;
import com.attendance.dto.request.student.GetStudentsByGroupRequest;
import com.attendance.dto.response.StudentResponse;

import java.util.List;

public interface StudentService {
    List<StudentResponse> getStudentsByGroup(GetStudentsByGroupRequest request);

    StudentResponse getStudentById(GetStudentByIdRequest request);

    StudentResponse addStudent(AddStudentRequest request);

    StudentResponse editStudent(EditStudentRequest request);

    void deleteStudent(DeleteStudentRequest request);
}