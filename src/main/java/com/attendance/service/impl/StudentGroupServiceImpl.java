package com.attendance.service.impl;

import com.attendance.dto.request.group.AddStudentGroupRequest;
import com.attendance.dto.request.group.DeleteStudentGroupRequest;
import com.attendance.dto.request.group.EditStudentGroupRequest;
import com.attendance.dto.request.group.GetStudentGroupByIdRequest;
import com.attendance.dto.request.group.GetStudentGroupsRequest;
import com.attendance.dto.response.StudentGroupResponse;
import com.attendance.model.StudentGroup;
import com.attendance.repository.StudentGroupRepository;
import com.attendance.service.StudentGroupService;

import java.util.ArrayList;
import java.util.List;

public class StudentGroupServiceImpl implements StudentGroupService {
    private final StudentGroupRepository studentGroupRepository;

    public StudentGroupServiceImpl(StudentGroupRepository studentGroupRepository) {
        this.studentGroupRepository = studentGroupRepository;
    }

    @Override
    public List<StudentGroupResponse> getStudentGroups(GetStudentGroupsRequest request) {
        List<StudentGroup> groups = studentGroupRepository.getAll();
        List<StudentGroupResponse> result = new ArrayList<>();

        for (StudentGroup group : groups) {
            result.add(toResponse(group));
        }

        return result;
    }

    @Override
    public StudentGroupResponse getStudentGroupById(GetStudentGroupByIdRequest request) {
        StudentGroup group = studentGroupRepository.getById(request.getId());

        if (group == null) {
            throw new IllegalArgumentException("Student group not found");
        }

        return toResponse(group);
    }

    @Override
    public StudentGroupResponse addStudentGroup(AddStudentGroupRequest request) {
        List<StudentGroup> groups = studentGroupRepository.getAll();

        for (StudentGroup group : groups) {
            if (group.getName().equalsIgnoreCase(request.getName())) {
                throw new IllegalArgumentException("Student group name must be unique");
            }
        }

        StudentGroup newGroup = new StudentGroup(null, request.getName());
        Integer id = studentGroupRepository.add(newGroup);

        return toResponse(studentGroupRepository.getById(id));
    }

    @Override
    public StudentGroupResponse editStudentGroup(EditStudentGroupRequest request) {
        StudentGroup existing = studentGroupRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Student group not found");
        }

        List<StudentGroup> groups = studentGroupRepository.getAll();

        for (StudentGroup group : groups) {
            if (!group.getId().equals(request.getId())
                    && group.getName().equalsIgnoreCase(request.getName())) {
                throw new IllegalArgumentException("Student group name must be unique");
            }
        }

        StudentGroup updated = new StudentGroup(request.getId(), request.getName());
        studentGroupRepository.update(updated);

        return toResponse(studentGroupRepository.getById(request.getId()));
    }

    @Override
    public void deleteStudentGroup(DeleteStudentGroupRequest request) {
        StudentGroup existing = studentGroupRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Student group not found");
        }

        studentGroupRepository.deleteById(request.getId());
    }

    private StudentGroupResponse toResponse(StudentGroup group) {
        return new StudentGroupResponse(group.getId(), group.getName());
    }
}