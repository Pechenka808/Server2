package com.attendance.service.impl;

import com.attendance.dto.request.teacher.AddTeacherRequest;
import com.attendance.dto.request.teacher.DeleteTeacherRequest;
import com.attendance.dto.request.teacher.EditTeacherRequest;
import com.attendance.dto.request.teacher.GetTeacherByIdRequest;
import com.attendance.dto.request.teacher.GetTeachersRequest;
import com.attendance.dto.response.TeacherResponse;
import com.attendance.model.Teacher;
import com.attendance.model.TeacherStatus;
import com.attendance.repository.TeacherRepository;
import com.attendance.service.TeacherService;

import java.util.ArrayList;
import java.util.List;

public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public List<TeacherResponse> getTeachers(GetTeachersRequest request) {
        List<Teacher> teachers = teacherRepository.getAll();
        List<TeacherResponse> result = new ArrayList<>();

        for (Teacher teacher : teachers) {
            result.add(toResponse(teacher));
        }

        return result;
    }

    @Override
    public TeacherResponse getTeacherById(GetTeacherByIdRequest request) {
        Teacher teacher = teacherRepository.getById(request.getId());

        if (teacher == null) {
            throw new IllegalArgumentException("Teacher not found");
        }

        return toResponse(teacher);
    }

    @Override
    public TeacherResponse addTeacher(AddTeacherRequest request) {
        List<Teacher> teachers = teacherRepository.getAll();

        for (Teacher teacher : teachers) {
            if (teacher.getLastName().equalsIgnoreCase(request.getLastName())
                    && teacher.getFirstName().equalsIgnoreCase(request.getFirstName())
                    && teacher.getMiddleName().equalsIgnoreCase(request.getMiddleName())) {
                throw new IllegalArgumentException("Teacher full name must be unique");
            }
        }

        Teacher newTeacher = new Teacher(
                null,
                request.getLastName(),
                request.getFirstName(),
                request.getMiddleName(),
                TeacherStatus.valueOf(request.getStatus())
        );

        Integer id = teacherRepository.add(newTeacher);
        return toResponse(teacherRepository.getById(id));
    }

    @Override
    public TeacherResponse editTeacher(EditTeacherRequest request) {
        Teacher existing = teacherRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Teacher not found");
        }

        List<Teacher> teachers = teacherRepository.getAll();

        for (Teacher teacher : teachers) {
            if (!teacher.getId().equals(request.getId())
                    && teacher.getLastName().equalsIgnoreCase(request.getLastName())
                    && teacher.getFirstName().equalsIgnoreCase(request.getFirstName())
                    && teacher.getMiddleName().equalsIgnoreCase(request.getMiddleName())) {
                throw new IllegalArgumentException("Teacher full name must be unique");
            }
        }

        Teacher updated = new Teacher(
                request.getId(),
                request.getLastName(),
                request.getFirstName(),
                request.getMiddleName(),
                TeacherStatus.valueOf(request.getStatus())
        );

        teacherRepository.update(updated);
        return toResponse(teacherRepository.getById(request.getId()));
    }

    @Override
    public void deleteTeacher(DeleteTeacherRequest request) {
        Teacher existing = teacherRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Teacher not found");
        }

        Teacher archivedTeacher = new Teacher(
                existing.getId(),
                existing.getLastName(),
                existing.getFirstName(),
                existing.getMiddleName(),
                TeacherStatus.ARCHIVED
        );

        teacherRepository.update(archivedTeacher);
    }

    private TeacherResponse toResponse(Teacher teacher) {
        return new TeacherResponse(
                teacher.getId(),
                teacher.getLastName(),
                teacher.getFirstName(),
                teacher.getMiddleName(),
                teacher.getStatus().name()
        );
    }
}