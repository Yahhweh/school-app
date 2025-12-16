package kegly.organisation.schoolconsoleapp.service.implementation;

import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Student;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentDao studentDao;

    public StudentServiceImpl(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public List<Student> findStudentsByCourseName(String courseName) {
        return studentDao.findByCourseName(courseName);
    }

    @Override
    public void addStudent(Student student) {
        studentDao.save(student);
    }

    @Override
    public void deleteStudent(int studentId) {
        studentDao.deleteById(studentId);
    }

    @Override
    public void enrollStudentToCourse(int studentId, int courseId) {
        studentDao.addCourseToStudent(studentId, courseId);
    }

    @Override
    public void removeStudentFromCourse(int studentId, int courseId) {
        studentDao.removeFromCourse(studentId, courseId);
    }

    @Override
    public List<Student> findAllStudents() {
        return studentDao.findAll();
    }
}