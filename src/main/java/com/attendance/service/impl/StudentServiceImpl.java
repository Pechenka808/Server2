package com.attendance.service.impl;

import com.attendance.dto.request.student.AddStudentRequest;
import com.attendance.dto.request.student.DeleteStudentRequest;
import com.attendance.dto.request.student.EditStudentRequest;
import com.attendance.dto.request.student.GetStudentByIdRequest;
import com.attendance.dto.request.student.GetStudentsByGroupRequest;
import com.attendance.dto.response.StudentResponse;
import com.attendance.model.Student;
import com.attendance.model.StudentStatus;
import com.attendance.repository.StudentGroupRepository;
import com.attendance.repository.StudentRepository;
import com.attendance.service.StudentService;

import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentGroupRepository studentGroupRepository;

    public StudentServiceImpl(StudentRepository studentRepository,
                              StudentGroupRepository studentGroupRepository) {
        this.studentRepository = studentRepository;
        this.studentGroupRepository = studentGroupRepository;
    }

    @Override
    public List<StudentResponse> getStudentsByGroup(GetStudentsByGroupRequest request) {
        if (studentGroupRepository.getById(request.getId()) == null) {
            throw new IllegalArgumentException("Student group not found");
        }

        List<Student> students = studentRepository.getAll();
        List<StudentResponse> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getGroupId().equals(request.getId())) {
                result.add(toResponse(student));
            }
        }

        return result;
    }

    @Override
    public StudentResponse getStudentById(GetStudentByIdRequest request) {
        Student student = studentRepository.getById(request.getId());

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        return toResponse(student);
    }

    @Override
    public StudentResponse addStudent(AddStudentRequest request) {
        validateGroupExists(request.getGroupId());

        List<Student> students = studentRepository.getAll();

        for (Student student : students) {
            if (student.getGroupId().equals(request.getGroupId())
                    && student.getLastName().equalsIgnoreCase(request.getLastName())
                    && student.getFirstName().equalsIgnoreCase(request.getFirstName())
                    && student.getMiddleName().equalsIgnoreCase(request.getMiddleName())) {
                throw new IllegalArgumentException("Student full name must be unique inside the group");
            }
        }

        Student newStudent = new Student(
                null,
                request.getLastName(),
                request.getFirstName(),
                request.getMiddleName(),
                request.getGroupId(),
                StudentStatus.valueOf(request.getStatus())
        );

        Integer id = studentRepository.add(newStudent);
        return toResponse(studentRepository.getById(id));
    }

    @Override
    public StudentResponse editStudent(EditStudentRequest request) {
        Student existing = studentRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Student not found");
        }

        validateGroupExists(request.getGroupId());

        List<Student> students = studentRepository.getAll();

        for (Student student : students) {
            if (!student.getId().equals(request.getId())
                    && student.getGroupId().equals(request.getGroupId())
                    && student.getLastName().equalsIgnoreCase(request.getLastName())
                    && student.getFirstName().equalsIgnoreCase(request.getFirstName())
                    && student.getMiddleName().equalsIgnoreCase(request.getMiddleName())) {
                throw new IllegalArgumentException("Student full name must be unique inside the group");
            }
        }

        Student updated = new Student(
                request.getId(),
                request.getLastName(),
                request.getFirstName(),
                request.getMiddleName(),
                request.getGroupId(),
                StudentStatus.valueOf(request.getStatus())
        );

        studentRepository.update(updated);
        return toResponse(studentRepository.getById(request.getId()));
    }

    @Override
    public void deleteStudent(DeleteStudentRequest request) {
        Student existing = studentRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Student not found");
        }

        Student expelledStudent = new Student(
                existing.getId(),
                existing.getLastName(),
                existing.getFirstName(),
                existing.getMiddleName(),
                existing.getGroupId(),
                StudentStatus.EXPELLED
        );

        studentRepository.update(expelledStudent);
    }

    private void validateGroupExists(Integer groupId) {
        if (studentGroupRepository.getById(groupId) == null) {
            throw new IllegalArgumentException("Student group not found");
        }
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getLastName(),
                student.getFirstName(),
                student.getMiddleName(),
                student.getGroupId(),
                student.getStatus().name()
        );
    }
}