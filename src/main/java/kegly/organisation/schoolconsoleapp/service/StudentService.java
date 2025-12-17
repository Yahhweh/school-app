package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> findStudentsByCourseName(String courseName) {
        return studentDao.findByCourseName(courseName);
    }

    public void addStudent(Student student) {
        studentDao.save(student);
    }

    public void deleteStudent(int studentId) {
        studentDao.deleteById(studentId);
    }

    public void enrollStudentToCourse(int studentId, int courseId) {
        studentDao.addCourseToStudent(studentId, courseId);
    }

    public void removeStudentFromCourse(int studentId, int courseId) {
        studentDao.removeFromCourse(studentId, courseId);
    }

    public List<Student> findAllStudents() {
        return studentDao.findAll();
    }
}