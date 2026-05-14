package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.repository.CourseRepository;
import kegly.organisation.schoolconsoleapp.repository.DaoException;
import kegly.organisation.schoolconsoleapp.repository.StudentRepository;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Student;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.hibernate.service.spi.ServiceException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Log4j2
@Transactional(readOnly = true)
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student> findStudentsByCourseName(String courseName) {
        List<Student> students = studentRepository.findByCoursesName(courseName);
        log.debug("Found {} students in DB by CourseName {}", students.size(), courseName);
        return students;
    }

    @Transactional
    public void renameStudent(Student student) {
        if (student == null) {
            log.error("Attempt to rename student to a null student object");
            throw new IllegalArgumentException("Student cannot be null");
        }
        if(student.getId() == null){
            log.error("Attempt to rename student that does not exist");
            throw new IllegalArgumentException("studentId cannot be null");
        }
        studentRepository.save(student);
        log.info("Student renamed successfully. Name: {}, Surname: {}", student.getFirstName(), student.getLastName());
    }

    @Transactional
    public void createStudent(Student student) {
        if (student == null) {
            log.error("Attempt to save a null student object");
            throw new IllegalArgumentException("Student cannot be null");
        }
        studentRepository.save(student);
        log.info("Student saved successfully. Name: {}, Surname: {}", student.getFirstName(), student.getLastName());
    }

    @Transactional
    public void deleteStudent(long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);

        if (student.isEmpty()) {
            log.warn("Student with ID {} not found for deletion", studentId);
            return;
        }
        studentRepository.delete(student.get());

        log.info("Student deleted. ID: {}", studentId);
    }

    @Transactional
    public void enrollStudentToCourse(long studentId, long courseId) {
        try {
            Optional<Course> course = courseRepository.findById(courseId);
            Optional<Student> student = studentRepository.findById(studentId);

            if (course.isPresent() && student.isPresent()) {
                if (student.get().getCourses().add(course.get()))
                    log.info("Student enrolled to course. StudentId: {}, CourseId: {}", studentId, courseId);
            }
        } catch (DaoException e) {
            throw new ServiceException("Failed to add course to student, student id: " + studentId
                + " course id: " + courseId, e);
        }
    }

    @Transactional
    public void removeStudentFromCourse(long studentId, long courseId) {
        try {
            Optional<Course> course = courseRepository.findById(courseId);
            Optional<Student> student = studentRepository.findById(studentId);

            if (course.isPresent() && student.isPresent()) {
                if (student.get().getCourses().remove(course.get())) {
                    log.info("Student removed from course. StudentId: {}, CourseId: {}", studentId, courseId);
                }
            }
        } catch (DaoException e) {
            throw new ServiceException("Failed to remove student from course, student id: " +
                studentId + "course id: " + courseId, e);
        }
    }

    public List<Student> findAllStudents() {
        List<Student> students = studentRepository.findAll();
        log.debug("Found {} students in DB", students.size());
        return students;
    }

    public Optional<Student> findStudent(long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        student.ifPresent(value -> log.debug("Fount student {}", value));
        return student;
    }

    public Page<Student> findAll(Pageable pageable) {
        log.debug("Trying to get paginated Students: {}", pageable);
        return studentRepository.findAll(pageable);
    }
}