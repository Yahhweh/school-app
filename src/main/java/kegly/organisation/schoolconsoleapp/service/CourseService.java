package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Log4j2
@Transactional(readOnly = true)
public class CourseService {

    private final CourseDao courseDao;

    public CourseService(CourseDao courseDao) {
        this.courseDao = courseDao;
    }

    public List<Course> findAllCourses() {

        List<Course> courses = courseDao.findAll();
        log.debug("Found {} courses ", courses.size());
        return courses;
    }

    @Transactional
    public void createCourse(Course course) {
        courseDao.save(course);
        log.debug("Course saved successfully. Name: {}, Description: {}", course.getName(), course.getDescription());
    }

    public List<Course> findGroupsByStudentId(int studentId) {
        List<Course> courses = courseDao.findByStudentId(studentId);
        log.debug("Found {} courses in db by  \"findGroupsByStudentId\" filter ", courses.size());
        return courses;
    }

    public Optional<Course> findGroupsByName(String courseName) {
        Optional<Course> course = courseDao.findByName(courseName);
        course.ifPresent(value -> log.debug("Found course {}", value));
        return course;
    }

    public Optional<Course> findCourse(int courseId){
            Optional<Course> course = courseDao.findById(courseId);
            course.ifPresent(value -> log.debug("Fount course {}", value));
            return course;
    }
}

