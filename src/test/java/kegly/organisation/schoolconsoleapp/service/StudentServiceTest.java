package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.jdbc.Sql;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
        List<Student> expected = Collections.singletonList(new Student("John", "Doe"));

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

        Group newGroup = getGroupEntity();
        Student mockStudent = new Student(newGroup, "Test", "User");

        when(studentDao.findStudentById(studentId)).thenReturn(mockStudent);

        studentService.deleteStudent(studentId);

        verify(studentDao).findStudentById(studentId);
        verify(studentDao).delete(mockStudent);
    }

    @Test
    void enrollStudentToCourse_shouldAddCourseToStudent_WhenEntitiesExist() {
        int studentId = 1;
        int courseId = 2;
        Student mockStudent = getStudentEntity();
        Course mockCourse = getCourseEntity();

        when(studentDao.findStudentById(studentId)).thenReturn(mockStudent);
        when(studentDao.findCourseById(courseId)).thenReturn(mockCourse);

        studentService.enrollStudentToCourse(studentId, courseId);

        verify(studentDao).findStudentById(studentId);
        verify(studentDao).findCourseById(courseId);

        assertThat(mockStudent.getStudentCourse().contains(mockCourse)).isTrue();
    }

    @Test
    void removeStudentFromCourse_shouldRemoveCourseFromCollection_WhenEntitiesExist() {
        int studentId = 1;
        int courseId = 10;

        Group newGroup = getGroupEntity();

        Student mockStudent = new Student(newGroup, "John", "Doe");
        Course mockCourse = new Course(courseId, "Biology", "Desc");

        mockStudent.getStudentCourse().add(mockCourse);

        when(studentDao.findStudentById(studentId)).thenReturn(mockStudent);
        when(studentDao.findCourseById(courseId)).thenReturn(mockCourse);

        studentService.removeStudentFromCourse(studentId, courseId);

        verify(studentDao).findStudentById(studentId);
        verify(studentDao).findCourseById(courseId);

        assertThat(mockStudent.getStudentCourse().contains(mockCourse)).isFalse();
        assertEquals(0, mockStudent.getStudentCourse().size());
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

    private Group getGroupEntity() {
        return new Group(1, "Group11");
    }
}