package com.attendance.service.impl;

import com.attendance.dto.request.lesson.AddLessonRequest;
import com.attendance.dto.request.lesson.DeleteLessonRequest;
import com.attendance.dto.request.lesson.EditLessonRequest;
import com.attendance.dto.request.lesson.GetLessonByIdRequest;
import com.attendance.dto.request.lesson.GetLessonsByGroupRequest;
import com.attendance.dto.request.lesson.GetLessonsByTeacherRequest;
import com.attendance.dto.response.LessonDetailsResponse;
import com.attendance.dto.response.LessonResponse;
import com.attendance.model.Attendance;
import com.attendance.model.Lesson;
import com.attendance.repository.AttendanceRepository;
import com.attendance.repository.LessonRepository;
import com.attendance.repository.StudentGroupRepository;
import com.attendance.repository.SubjectRepository;
import com.attendance.repository.TeacherRepository;
import com.attendance.service.LessonService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LessonServiceImpl implements LessonService {
    private final LessonRepository lessonRepository;
    private final AttendanceRepository attendanceRepository;
    private final StudentGroupRepository studentGroupRepository;
    private final TeacherRepository teacherRepository;
    private final SubjectRepository subjectRepository;

    public LessonServiceImpl(LessonRepository lessonRepository,
                             AttendanceRepository attendanceRepository,
                             StudentGroupRepository studentGroupRepository,
                             TeacherRepository teacherRepository,
                             SubjectRepository subjectRepository) {
        this.lessonRepository = lessonRepository;
        this.attendanceRepository = attendanceRepository;
        this.studentGroupRepository = studentGroupRepository;
        this.teacherRepository = teacherRepository;
        this.subjectRepository = subjectRepository;
    }

    @Override
    public List<LessonResponse> getLessonsByGroup(GetLessonsByGroupRequest request) {
        if (studentGroupRepository.getById(request.getGroupId()) == null) {
            throw new IllegalArgumentException("Student group not found");
        }

        LocalDate startDate = LocalDate.parse(request.getStartDate());
        LocalDate endDate = LocalDate.parse(request.getEndDate());

        List<Lesson> lessons = lessonRepository.getByGroupIdAndDateRange(
                request.getGroupId(),
                startDate,
                endDate
        );

        List<LessonResponse> result = new ArrayList<>();

        for (Lesson lesson : lessons) {
            result.add(toLessonResponse(lesson));
        }

        return result;
    }

    @Override
    public List<LessonResponse> getLessonsByTeacher(GetLessonsByTeacherRequest request) {
        if (teacherRepository.getById(request.getTeacherId()) == null) {
            throw new IllegalArgumentException("Teacher not found");
        }

        LocalDate startDate = LocalDate.parse(request.getStartDate());
        LocalDate endDate = LocalDate.parse(request.getEndDate());

        List<Lesson> lessons = lessonRepository.getByTeacherIdAndDateRange(
                request.getTeacherId(),
                startDate,
                endDate
        );

        List<LessonResponse> result = new ArrayList<>();

        for (Lesson lesson : lessons) {
            result.add(toLessonResponse(lesson));
        }

        return result;
    }

    @Override
    public LessonDetailsResponse getLessonById(GetLessonByIdRequest request) {
        Lesson lesson = lessonRepository.getById(request.getId());

        if (lesson == null) {
            throw new IllegalArgumentException("Lesson not found");
        }

        Attendance attendance = attendanceRepository.getByLessonId(request.getId());

        List<Integer> presentStudentIds = new ArrayList<>();
        if (attendance != null && attendance.getPresentStudentIds() != null) {
            presentStudentIds = attendance.getPresentStudentIds();
        }

        return new LessonDetailsResponse(
                lesson.getId(),
                lesson.getGroupId(),
                lesson.getTeacherId(),
                lesson.getSubjectId(),
                lesson.getLessonNumber(),
                lesson.getDate().toString(),
                presentStudentIds
        );
    }

    @Override
    public LessonResponse addLesson(AddLessonRequest request) {
        validateReferences(request.getGroupId(), request.getTeacherId(), request.getSubjectId());

        Lesson newLesson = new Lesson(
                null,
                request.getGroupId(),
                request.getTeacherId(),
                request.getSubjectId(),
                request.getLessonNumber(),
                LocalDate.parse(request.getDate())
        );

        Integer id = lessonRepository.add(newLesson);

        Attendance attendance = new Attendance(id, new ArrayList<Integer>());
        attendanceRepository.addByLessonId(id, attendance);

        return toLessonResponse(lessonRepository.getById(id));
    }

    @Override
    public LessonResponse editLesson(EditLessonRequest request) {
        Lesson existing = lessonRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Lesson not found");
        }

        validateReferences(request.getGroupId(), request.getTeacherId(), request.getSubjectId());

        Lesson updated = new Lesson(
                request.getId(),
                request.getGroupId(),
                request.getTeacherId(),
                request.getSubjectId(),
                request.getLessonNumber(),
                LocalDate.parse(request.getDate())
        );

        lessonRepository.update(updated);
        return toLessonResponse(lessonRepository.getById(request.getId()));
    }

    @Override
    public void deleteLesson(DeleteLessonRequest request) {
        Lesson existing = lessonRepository.getById(request.getId());

        if (existing == null) {
            throw new IllegalArgumentException("Lesson not found");
        }

        lessonRepository.deleteById(request.getId());
        attendanceRepository.deleteByLessonId(request.getId());
    }

    private void validateReferences(Integer groupId, Integer teacherId, Integer subjectId) {
        if (studentGroupRepository.getById(groupId) == null) {
            throw new IllegalArgumentException("Student group not found");
        }

        if (teacherRepository.getById(teacherId) == null) {
            throw new IllegalArgumentException("Teacher not found");
        }

        if (subjectRepository.getById(subjectId) == null) {
            throw new IllegalArgumentException("Subject not found");
        }
    }

    private LessonResponse toLessonResponse(Lesson lesson) {
        return new LessonResponse(
                lesson.getId(),
                lesson.getGroupId(),
                lesson.getTeacherId(),
                lesson.getSubjectId(),
                lesson.getLessonNumber(),
                lesson.getDate().toString()
        );
    }
}