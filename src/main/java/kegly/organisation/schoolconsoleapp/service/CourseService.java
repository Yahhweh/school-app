package kegly.organisation.schoolconsoleapp.service;

import jakarta.persistence.EntityNotFoundException;
import kegly.organisation.schoolconsoleapp.repository.CourseRepository;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.repository.ServiceException;
import kegly.organisation.schoolconsoleapp.service.dto.request.CourseRequestDto;
import kegly.organisation.schoolconsoleapp.service.mapper.CourseMapper;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Log4j2
@Transactional(readOnly = true)
@AllArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public List<Course> findAllCourses() {

        List<Course> courses = courseRepository.findAll();
        log.debug("Found {} courses ", courses.size());
        return courses;
    }

    @Transactional
    public void createCourse(Course course) {
        courseRepository.save(course);
        log.debug("Course saved successfully. Name: {}, Description: {}", course.getName(), course.getDescription());
    }

    @Transactional
    public Course createCourse(CourseRequestDto dto) {
        Course course = courseMapper.toEntity(dto);
        courseRepository.save(course);
        log.debug("Course saved successfully. Name: {}, Description: {}", course.getName(), course.getDescription());
        return course;
    }

    public List<Course> findGroupsByStudentId(int studentId) {
        List<Course> courses = courseRepository.findByStudentId(studentId);
        log.debug("Found {} courses in db by  \"findGroupsByStudentId\" filter ", courses.size());
        return courses;
    }

    public Optional<Course> findGroupsByName(String courseName) {
        Optional<Course> course = courseRepository.findByName(courseName);
        course.ifPresent(value -> log.debug("Found course {}", value));
        return course;
    }

    public Course findCourse(long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ServiceException("Course not Found, id: " + courseId));
        log.debug("Fount course {}", course);
        return course;
    }

    @Transactional
    public void remove(Long courseId){
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found, id: " + courseId));
        courseRepository.delete(course);
    }

    @Transactional
    public Course update(Long id, CourseRequestDto dto) {
        Course course = courseRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Course not found: " + id));
        return courseMapper.updateEntityFromDto(course, dto);
    }
}

