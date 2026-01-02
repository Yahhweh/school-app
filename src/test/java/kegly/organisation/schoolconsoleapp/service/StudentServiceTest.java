package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@SpringBootTest(classes = {StudentService.class})
class StudentServiceTest {

    @MockitoBean
    private StudentDao studentDao;
    @MockitoBean
    private CourseDao courseDao;

    @Autowired
    private StudentService studentService;

    @Test
    void findStudentsByCourseName_shouldReturnStudent_WhenCourseNameExists() {
        Course newCourse = getCourseEntity();
        List<Student> expected = Collections.singletonList(new Student("John", "Doe"));

        when(studentDao.findByCoursesName(newCourse.getName())).thenReturn(expected);

        List<Student> result = studentService.findStudentsByCourseName(newCourse.getName());

        verify(studentDao).findByCoursesName(newCourse.getName());

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void createStudent_shouldCallDaoClass_WhenStudentProvided() {
        Student newStudent = getStudentEntity();

        studentService.createStudent(newStudent);

        verify(studentDao).save(newStudent);
    }

    @Test
    void deleteStudent_callDaoDelete_whenIdIsProvided() {
        long studentId = 5;

        Group newGroup = getGroupEntity();
        Student mockStudent = new Student(newGroup, "Test", "User");

        when(studentDao.findById(studentId)).thenReturn(Optional.of(mockStudent));

        studentService.deleteStudent(studentId);

        verify(studentDao).findById(studentId);
        verify(studentDao).delete(mockStudent);
    }

    @Test
    void enrollStudentToCourse_shouldAddCourseToStudent_WhenEntitiesExist() {
        long studentId = 1;
        long courseId = 2;
        Student mockStudent = getStudentEntity();
        Course mockCourse = getCourseEntity();

        when(studentDao.findById(studentId)).thenReturn(Optional.of(mockStudent));
        when(courseDao.findById(courseId)).thenReturn(Optional.of(mockCourse));

        studentService.enrollStudentToCourse(studentId, courseId);

        verify(studentDao).findById(studentId);
        verify(courseDao).findById(courseId);

        assertThat(mockStudent.getCourses().contains(mockCourse)).isTrue();
    }

    @Test
    void removeStudentFromCourse_shouldRemoveCourseFromCollection_WhenEntitiesExist() {
        long studentId = 1;
        long courseId = 10;

        Group newGroup = getGroupEntity();

        Student mockStudent = new Student(newGroup, "John", "Doe");
        Course mockCourse = new Course(courseId, "Biology", "Desc");

        mockStudent.getCourses().add(mockCourse);

        when(studentDao.findById(studentId)).thenReturn(Optional.of(mockStudent));
        when(courseDao.findById(courseId)).thenReturn(Optional.of(mockCourse));

        studentService.removeStudentFromCourse(studentId, courseId);

        verify(studentDao).findById(studentId);
        verify(courseDao).findById(courseId);

        assertThat(mockStudent.getCourses().contains(mockCourse)).isFalse();
        assertEquals(0, mockStudent.getCourses().size());
    }

    @Test
    void findAllStudents_FindAllStudents_WhenStudentsExists() {
        Student student = getStudentEntity();

        when(studentDao.findAll()).thenReturn(List.of(getStudentEntity()));

        assertThat(studentService.findAllStudents()).isEqualTo(List.of(student));
    }

    @Test
    void findStudent_FindStudentById_WhenStudentExists() {
        long studentId = 1;
        Student expectedStudent = new Student(studentId, null, "StudentName1", "StudentSureName1");
        when(studentDao.findById(studentId)).thenReturn(Optional.of(expectedStudent));

        Optional<Student> result = studentService.findStudent(studentId);

        assertThat(result)
            .isPresent()
            .contains(expectedStudent);
    }

    @Test
    void renameStudent_throwIllegalArgumentException_WhenStudentIdIsNull() {

        Student studentWithNoId = new Student(null, null, "name", "sureName");
        when(studentDao.findById(anyLong())).thenReturn(Optional.of(studentWithNoId));

        Student student = studentDao.findById(1L)
            .orElseThrow(() -> new AssertionError("Student not found"));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            studentService.renameStudent(student);
        });

        assertThat("studentId cannot be null").isEqualTo(exception.getMessage());
    }

    private Course getCourseEntity() {
        return new Course("Math1", "Math Description1");
    }

    private Student getStudentEntity() {
        return new Student("StudentName", "StudentSureName");
    }

    private Group getGroupEntity() {
        return new Group(1L, "Group11");
    }
}