package com.attendance.server;

import com.attendance.controller.LessonController;
import com.attendance.controller.StudentController;
import com.attendance.controller.StudentGroupController;
import com.attendance.controller.SubjectController;
import com.attendance.controller.TeacherController;
import com.attendance.dto.request.group.AddStudentGroupRequest;
import com.attendance.dto.request.group.DeleteStudentGroupRequest;
import com.attendance.dto.request.group.EditStudentGroupRequest;
import com.attendance.dto.request.group.GetStudentGroupByIdRequest;
import com.attendance.dto.request.group.GetStudentGroupsRequest;
import com.attendance.dto.request.lesson.AddLessonRequest;
import com.attendance.dto.request.lesson.DeleteLessonRequest;
import com.attendance.dto.request.lesson.EditLessonRequest;
import com.attendance.dto.request.lesson.GetLessonByIdRequest;
import com.attendance.dto.request.lesson.GetLessonsByGroupRequest;
import com.attendance.dto.request.lesson.GetLessonsByTeacherRequest;
import com.attendance.dto.request.student.AddStudentRequest;
import com.attendance.dto.request.student.DeleteStudentRequest;
import com.attendance.dto.request.student.EditStudentRequest;
import com.attendance.dto.request.student.GetStudentByIdRequest;
import com.attendance.dto.request.student.GetStudentsByGroupRequest;
import com.attendance.dto.request.subject.AddSubjectRequest;
import com.attendance.dto.request.subject.DeleteSubjectRequest;
import com.attendance.dto.request.subject.EditSubjectRequest;
import com.attendance.dto.request.subject.GetSubjectByIdRequest;
import com.attendance.dto.request.subject.GetSubjectsRequest;
import com.attendance.dto.request.teacher.AddTeacherRequest;
import com.attendance.dto.request.teacher.DeleteTeacherRequest;
import com.attendance.dto.request.teacher.EditTeacherRequest;
import com.attendance.dto.request.teacher.GetTeacherByIdRequest;
import com.attendance.dto.request.teacher.GetTeachersRequest;
import com.attendance.http.ResponseEntity;

import java.util.List;

public class Server {
    private final StudentGroupController studentGroupController;
    private final StudentController studentController;
    private final TeacherController teacherController;
    private final SubjectController subjectController;
    private final LessonController lessonController;

    public Server(StudentGroupController studentGroupController,
                  StudentController studentController,
                  TeacherController teacherController,
                  SubjectController subjectController,
                  LessonController lessonController) {
        this.studentGroupController = studentGroupController;
        this.studentController = studentController;
        this.teacherController = teacherController;
        this.subjectController = subjectController;
        this.lessonController = lessonController;
    }

    public ResponseEntity<?> execute(String path, Object request) {
        try {
            switch (path) {
                // Student groups
                case "/getStudentGroups":
                    return studentGroupController.getStudentGroups((GetStudentGroupsRequest) request);

                case "/getStudentGroupById":
                    return studentGroupController.getStudentGroupById((GetStudentGroupByIdRequest) request);

                case "/addStudentGroup":
                    return studentGroupController.addStudentGroup((AddStudentGroupRequest) request);

                case "/editStudentGroup":
                    return studentGroupController.editStudentGroup((EditStudentGroupRequest) request);

                case "/deleteStudentGroup":
                    return studentGroupController.deleteStudentGroup((DeleteStudentGroupRequest) request);

                // Students
                case "/getStudentsByGroup":
                    return studentController.getStudentsByGroup((GetStudentsByGroupRequest) request);

                case "/getStudentById":
                    return studentController.getStudentById((GetStudentByIdRequest) request);

                case "/addStudent":
                    return studentController.addStudent((AddStudentRequest) request);

                case "/editStudent":
                    return studentController.editStudent((EditStudentRequest) request);

                case "/deleteStudent":
                    return studentController.deleteStudent((DeleteStudentRequest) request);

                // Teachers
                case "/getTeachers":
                    return teacherController.getTeachers((GetTeachersRequest) request);

                case "/getTeacherById":
                    return teacherController.getTeacherById((GetTeacherByIdRequest) request);

                case "/addTeacher":
                    return teacherController.addTeacher((AddTeacherRequest) request);

                case "/editTeacher":
                    return teacherController.editTeacher((EditTeacherRequest) request);

                case "/deleteTeacher":
                    return teacherController.deleteTeacher((DeleteTeacherRequest) request);

                // Subjects
                case "/getSubjects":
                    return subjectController.getSubjects((GetSubjectsRequest) request);

                case "/getSubjectById":
                    return subjectController.getSubjectById((GetSubjectByIdRequest) request);

                case "/addSubject":
                    return subjectController.addSubject((AddSubjectRequest) request);

                case "/editSubject":
                    return subjectController.editSubject((EditSubjectRequest) request);

                case "/deleteSubject":
                    return subjectController.deleteSubject((DeleteSubjectRequest) request);

                // Lessons
                case "/getLessonsByGroup":
                    return lessonController.getLessonsByGroup((GetLessonsByGroupRequest) request);

                case "/getLessonsByTeacher":
                    return lessonController.getLessonsByTeacher((GetLessonsByTeacherRequest) request);

                case "/getLessonById":
                    return lessonController.getLessonById((GetLessonByIdRequest) request);

                case "/addLesson":
                    return lessonController.addLesson((AddLessonRequest) request);

                case "/editLesson":
                    return lessonController.editLesson((EditLessonRequest) request);

                case "/deleteLesson":
                    return lessonController.deleteLesson((DeleteLessonRequest) request);

                default:
                    return new ResponseEntity<>(List.of("Unknown endpoint"), 400);
            }
        } catch (ClassCastException e) {
            return new ResponseEntity<>(List.of("Invalid request type for endpoint"), 400);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of("Internal processing error"), 422);
        }
    }
}