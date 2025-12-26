package kegly.organisation.schoolconsoleapp.dao;

import kegly.organisation.schoolconsoleapp.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseDao {
    List<Course> findAll();

    void save(Course course);

    List<Course> findByStudentId(int studentId);

    Optional<Course> findByName(String courseName);

    Optional<Course> findById(int courseId);
}
