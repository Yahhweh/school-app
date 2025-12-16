package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    List<Course> getAllCourses();

    void addCourse(Course course);

    List<Course> findGroupsByStudentId(int studentId);

    Optional<Course> findGroupsByName(String courseName);
}

