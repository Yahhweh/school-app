package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseDao courseDao;

    public CourseService(CourseDao courseDao) {
        this.courseDao = courseDao;
    }

    public List<Course> findAllCourses() {
        return courseDao.findAll();
    }

    public void createCourse(Course course) {
        courseDao.save(course);
    }

    public List<Course> findGroupsByStudentId(int studentId) {
        return courseDao.findByStudentId(studentId);
    }

    public Optional<Course> findGroupsByName(String courseName) {
        return courseDao.findByName(courseName);
    }
}

