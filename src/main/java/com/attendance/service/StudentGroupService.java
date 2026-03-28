package com.attendance.service;

import com.attendance.dto.request.group.AddStudentGroupRequest;
import com.attendance.dto.request.group.DeleteStudentGroupRequest;
import com.attendance.dto.request.group.EditStudentGroupRequest;
import com.attendance.dto.request.group.GetStudentGroupByIdRequest;
import com.attendance.dto.request.group.GetStudentGroupsRequest;
import com.attendance.dto.response.StudentGroupResponse;

import java.util.List;

public interface StudentGroupService {
    List<StudentGroupResponse> getStudentGroups(GetStudentGroupsRequest request);

    StudentGroupResponse getStudentGroupById(GetStudentGroupByIdRequest request);

    StudentGroupResponse addStudentGroup(AddStudentGroupRequest request);

    StudentGroupResponse editStudentGroup(EditStudentGroupRequest request);

    void deleteStudentGroup(DeleteStudentGroupRequest request);
}