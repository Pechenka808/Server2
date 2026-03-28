package com.attendance.service.impl;

import com.attendance.dto.request.subject.AddSubjectRequest;
import com.attendance.dto.request.subject.DeleteSubjectRequest;
import com.attendance.dto.request.subject.EditSubjectRequest;
import com.attendance.dto.request.subject.GetSubjectByIdRequest;
import com.attendance.dto.request.subject.GetSubjectsRequest;
import com.attendance.dto.response.SubjectResponse;
import com.attendance.model.Subject;
import com.attendance.repository.SubjectRepository;
import com.attendance.service.SubjectService;

import java.util.ArrayList;
import java.util.List;

public class SubjectServiceImpl implements SubjectService {
    private final SubjectRepository subjectRepository;

    public SubjectServiceImpl(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    public List<SubjectResponse> getSubjects(GetSubjectsRequest request) {
        List<Subject> subjects = subjectRepository.getAll();
        List<SubjectResponse> result = new ArrayList<>();

        for (Subject subject : subjects) {
            result.add(toResponse(subject));
        }

        return result;
    }

    @Override
    public SubjectResponse getSubjectById(GetSubjectByIdRequest request) {
        Subject subject = subjectRepository.getById(request.getId());

        if (subject == null) {
            throw new IllegalArgumentException("Subject not found");
        }

        return toResponse(subject);
    }

    @Override
    public SubjectResponse addSubject(AddSubjectRequest request) {
        List<Subject> subjects = subjectRepository.getAll();

        for (Subject subject : subjects) {
            if (subject.getName().equalsIgnoreCase(request.getName())) {
                throw new IllegalArgumentException("Subject name must be unique");
            }
        }

        Subject newSubject = new Subject(null, request.getName());
        Integer id = subjectRepository.add(newSubject);

        return toResponse(subjectRepository.getById(id));
    }

    @Override
    public SubjectResponse editSubject(EditSubjectRequest request) {
        Subject existing = subjectRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Subject not found");
        }

        List<Subject> subjects = subjectRepository.getAll();

        for (Subject subject : subjects) {
            if (!subject.getId().equals(request.getId())
                    && subject.getName().equalsIgnoreCase(request.getName())) {
                throw new IllegalArgumentException("Subject name must be unique");
            }
        }

        Subject updated = new Subject(request.getId(), request.getName());
        subjectRepository.update(updated);

        return toResponse(subjectRepository.getById(request.getId()));
    }

    @Override
    public void deleteSubject(DeleteSubjectRequest request) {
        Subject existing = subjectRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Subject not found");
        }

        subjectRepository.deleteById(request.getId());
    }

    private SubjectResponse toResponse(Subject subject) {
        return new SubjectResponse(subject.getId(), subject.getName());
    }
}