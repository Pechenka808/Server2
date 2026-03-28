package com.attendance.service;

import com.attendance.dto.request.subject.AddSubjectRequest;
import com.attendance.dto.request.subject.DeleteSubjectRequest;
import com.attendance.dto.request.subject.EditSubjectRequest;
import com.attendance.dto.request.subject.GetSubjectByIdRequest;
import com.attendance.dto.request.subject.GetSubjectsRequest;
import com.attendance.dto.response.SubjectResponse;

import java.util.List;

public interface SubjectService {
    List<SubjectResponse> getSubjects(GetSubjectsRequest request);

    SubjectResponse getSubjectById(GetSubjectByIdRequest request);

    SubjectResponse addSubject(AddSubjectRequest request);

    SubjectResponse editSubject(EditSubjectRequest request);

    void deleteSubject(DeleteSubjectRequest request);
}