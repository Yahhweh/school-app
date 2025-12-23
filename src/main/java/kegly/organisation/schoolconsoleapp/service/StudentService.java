package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Student;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
public class StudentService {

    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> findStudentsByCourseName(String courseName) {
        List<Student> students = studentDao.findByCourseName(courseName);
        log.debug("Found {} students in DB by CourseName {}", students.size(), courseName);
        return students;
    }

    public void addStudent(Student student) {
        studentDao.save(student);
        log.info("Student saved successfully. Name: {}, Surname: {}", student.getFirstName(), student.getLastName());
    }

    public void deleteStudent(int studentId) {
        studentDao.deleteById(studentId);
        log.info("Student deleted. ID: {}", studentId);
    }

    public void enrollStudentToCourse(int studentId, int courseId) {
        studentDao.addCourseToStudent(studentId, courseId);
        log.info("Student enrolled to course. StudentId: {}, CourseId: {}", studentId, courseId);
    }

    public void removeStudentFromCourse(int studentId, int courseId) {
        studentDao.removeFromCourse(studentId, courseId);
        log.info("Student removed from course. StudentId: {}, CourseId: {}", studentId, courseId);
    }

    public List<Student> findAllStudents() {
        List<Student> students = studentDao.findAll();
        log.debug("Found {} students in DB", students.size());
        return students;
    }
}