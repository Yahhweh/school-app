package kegly.organisation.schoolconsoleapp.dao;

import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentDao {
    void save(Student student);

    List<Student> findAll();

    Student findStudentById(int studentId);

    Course findCourseById(int courseId);

    void delete(Student student);

    List<Student> findByCourseName(String courseName);

    void update(Student student);

    Optional<Student> findById(int studentId);
}
