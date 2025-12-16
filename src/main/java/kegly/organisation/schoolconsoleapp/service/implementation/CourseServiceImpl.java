package kegly.organisation.schoolconsoleapp.service.implementation;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    CourseDao courseDao;

    public CourseServiceImpl(CourseDao courseDao) {
        this.courseDao = courseDao;
    }

    @Override
    public List<Course> getAllCourses() {
        return courseDao.findAll();
    }

    @Override
    public void addCourse(Course course) {
        courseDao.save(course);
    }

    @Override
    public List<Course> findGroupsByStudentId(int studentId) {
        return courseDao.findByStudentId(studentId);
    }

    @Override
    public Optional<Course> findGroupsByName(String courseName) {
        return courseDao.findByName(courseName);
    }
}

