package kegly.organisation.schoolconsoleapp.service;

import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Student;
import lombok.extern.log4j.Log4j2;
import org.hibernate.service.spi.ServiceException;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
public class StudentService {

    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Transactional
    public List<Student> findStudentsByCourseName(String courseName) {
        List<Student> students = studentDao.findByCourseName(courseName);
        log.debug("Found {} students in DB by CourseName {}", students.size(), courseName);
        return students;
    }

    @Transactional
    public void addStudent(Student student) {
        studentDao.save(student);
        log.info("Student saved successfully. Name: {}, Surname: {}", student.getFirstName(), student.getLastName());
    }

    @Transactional
    public void deleteStudent(int studentId) {
        Student student = studentDao.findStudentById(studentId);

        if (student == null) {
            log.warn("Student with ID {} not found for deletion", studentId);
            return;
        }
        studentDao.delete(student);

        log.info("Student deleted. ID: {}", studentId);
    }

    @Transactional
    public void enrollStudentToCourse(int studentId, int courseId) {
        try {
            Course course = studentDao.findCourseById(courseId);
            Student student = studentDao.findStudentById(studentId);

            if (course != null && student != null)
                student.getStudentCourse().add(course);
            log.info("Student enrolled to course. StudentId: {}, CourseId: {}", studentId, courseId);
        }catch (DaoException e){
            throw new ServiceException("Failed to add course to student, student id: " + studentId
                + " course id: " + courseId, e);
        }
    }

    @Transactional
    public void removeStudentFromCourse(int studentId, int courseId) {
        try {
            Course course = studentDao.findCourseById(courseId);
            Student student = studentDao.findStudentById(studentId);

            if(course!= null && student != null) {
                student.getStudentCourse().remove(course);
                log.info("Student removed from course. StudentId: {}, CourseId: {}", studentId, courseId);
            }
        } catch (DaoException e) {
            throw new ServiceException("Failed to remove student from course, student id: " +
                studentId + "course id: " + courseId, e);
        }
    }

    @Transactional
    public List<Student> findAllStudents() {
        List<Student> students = studentDao.findAll();
        log.debug("Found {} students in DB", students.size());
        return students;
    }
}