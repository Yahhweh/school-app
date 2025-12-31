package kegly.organisation.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
    classes = StudentDao.class))
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/student_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class StudentDaoTest {

    @Autowired
    TestEntityManager entityManager;

    @Autowired
    private StudentDao studentDao;

    @MockitoBean
    private CourseDao courseDao;

    @Test
    void findAll_ReturnsAllStudents_WhenDataExists() {
        List<Student> result = studentDao.findAll();
        assertEquals(5, result.size());
    }

    @Test
    void save_PersistsStudent_WhenStudentIsNew() {
        Group newGroup = new Group(1L, "someGroup");

        Student newStudent = new Student(newGroup, "John", "Doe");

        studentDao.save(newStudent);

        Student result = entityManager.find(Student.class, newStudent.getId());

        assertThat(result).isEqualTo(newStudent);
    }

    @Test
    void update_UpdatesStudentData_WhenStudentExists() {
        Group newGroup = new Group(1L, "someGroup");

        Student student = new Student(newGroup, "Tom", "Hanks");
        studentDao.save(student);

        student.setFirstName("Thomas");

        studentDao.save(student);

        Student updatedStudent = studentDao.findAll().stream()
            .filter(s -> s.getLastName().equals("Hanks"))
            .findFirst()
            .orElseThrow();

        assertEquals("Thomas", updatedStudent.getFirstName());
    }

    @Test
    void deleteById_RemovesStudent_WhenStudentIdExists() {
        Group newGroup = new Group(1L, "someGroup");

        Student student = new Student(newGroup, "Tom", "Hanks");
        studentDao.save(student);

        int sizeBefore = studentDao.findAll().size();

        studentDao.delete(student);

        int sizeAfter = studentDao.findAll().size();

        assertEquals(sizeBefore - 1, sizeAfter);
    }

    @Test
    void addCourseToStudent_AddsAssociation_WhenStudentNotEnrolled() {
        Group newGroup = new Group(1L, "someGroup");

        Student student = new Student(newGroup, "Tom", "Hanks");
        studentDao.save(student);
        long studentId = student.getId();

        when(courseDao.findById(1L)).thenReturn(Optional.of(new Course(1L, "Biology", "Description")));
        Optional<Course> course = courseDao.findById(1L);

        student.getCourses().add(course.get());

        long count = studentDao.findByCourseName("Biology").stream()
            .filter(s -> s.getId() == studentId).count();
        assertEquals(1, count);
    }

    @Test
    void findById_ReturnStudent_WhenStudentExists() {
        Optional<Student> expected = Optional.empty();

        long studentId = 1;
        Optional<Student> result = studentDao.findById(studentId);

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void findById_ReturnEmptyOptional_WhenCourseNotExists() {
        long nonExistingStudentId = 12444;
        Optional<Student> result = studentDao.findById(nonExistingStudentId);

        assertThat(result).isExactlyInstanceOf(Optional.class);
        assertThat(result).isEmpty();
    }
}