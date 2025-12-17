package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest(classes = {StudentService.class})
class StudentServiceTest {

    @MockitoBean
    private StudentDao studentDao;

    @Autowired
    private StudentService studentService;

    @Test
    void findStudentsByCourseName_shouldReturnStudent_WhenCourseNameExists() {
        Course newCourse = getCourseEntity();
        List<Student> expected = Collections.singletonList(new Student(1, 1, "John", "Doe"));

        when(studentDao.findByCourseName(newCourse.getName())).thenReturn(expected);

        List<Student> result = studentService.findStudentsByCourseName(newCourse.getName());

        verify(studentDao).findByCourseName(newCourse.getName());

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void addStudent_shouldCallDaoClass_WhenStudentProvided() {
        Student newStudent = getStudentEntity();

        studentService.addStudent(newStudent);

        verify(studentDao).save(newStudent);
    }

    @Test
    void deleteStudent_callDaoDelete_whenIdIsProvided() {
        int studentId = 5;

        studentService.deleteStudent(studentId);

        verify(studentDao).deleteById(studentId);
    }

    @Test
    void enrollStudentToCourse_callDaoAdd_whenIdsAreRight() {
        int studentId = 1;
        int courseId = 2;

        studentService.enrollStudentToCourse(studentId, courseId);

        verify(studentDao).addCourseToStudent(studentId, courseId);
    }

    @Test
    void removeStudentFromCourse_callDaoRemove_whenIdsAreRight() {
        int studentId = 1;
        int courseId = 2;

        studentService.removeStudentFromCourse(studentId, courseId);

        verify(studentDao).removeFromCourse(studentId, courseId);
    }

    @Test
    void findAllStudents_FindAllStudents_WhenStudentsExists() {
        Student student = getStudentEntity();

        when(studentDao.findAll()).thenReturn(List.of(getStudentEntity()));

        assertThat(studentService.findAllStudents()).isEqualTo(List.of(student));

    }

    private Course getCourseEntity() {
        return new Course("Math1", "Math Description1");
    }

    private Student getStudentEntity() {
        return new Student("StudentName", "StudentSureName");
    }
}