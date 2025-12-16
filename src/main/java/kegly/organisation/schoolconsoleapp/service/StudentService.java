package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> findStudentsByCourseName(String courseName);

    void addStudent(Student student);

    void deleteStudent(int studentId);

    void enrollStudentToCourse(int studentId, int courseId);

    void removeStudentFromCourse(int studentId, int courseId);

    List<Student> findAllStudents();
}
