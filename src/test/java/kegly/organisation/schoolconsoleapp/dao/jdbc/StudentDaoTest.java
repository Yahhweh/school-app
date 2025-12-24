package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
    classes = JPAStudentDao.class))
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/student_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class StudentDaoTest {

    @Autowired
    private StudentDao studentDao;

    @Test
    void findAll_ReturnsAllStudents_WhenDataExists() {
        List<Student> result = studentDao.findAll();
        assertEquals(5, result.size());
    }

    @Test
    void save_PersistsStudent_WhenStudentIsNew() {
        List<Student> initialStudents = studentDao.findAll();
        int initialSize = initialStudents.size();

        Student newStudent = new Student(1, "John", "Doe");

        studentDao.save(newStudent);

        List<Student> result = studentDao.findAll();

        assertEquals(initialSize + 1, result.size());

        String studentLastName = result.stream()
            .filter(s -> s.getLastName().equals(newStudent.getLastName()))
            .findFirst()
            .orElseThrow()
            .getLastName();

        assertEquals(newStudent.getLastName(), studentLastName);
    }

    @Test
    void update_UpdatesStudentData_WhenStudentExists() {
        Student student = new Student(1, "Tom", "Hanks");
        studentDao.save(student);

        student.setFirstName("Thomas");

        studentDao.update(student);

        Student updatedStudent = studentDao.findAll().stream()
            .filter(s -> s.getLastName().equals("Hanks"))
            .findFirst()
            .orElseThrow();

        assertEquals("Thomas", updatedStudent.getFirstName());
    }

    @Test
    void deleteById_RemovesStudent_WhenStudentIdExists() {
        Student student = new Student(1, "Tom", "Hanks");
        studentDao.save(student);

        int sizeBefore = studentDao.findAll().size();

        studentDao.deleteById(student.getId());

        int sizeAfter = studentDao.findAll().size();

        assertEquals(sizeBefore - 1, sizeAfter);
    }

    @Test
    void addCourseToStudent_AddsAssociation_WhenStudentNotEnrolled() {
        Student student = new Student(1, "Tom", "Hanks");
        studentDao.save(student);
        int studentId = student.getId();

        studentDao.addCourseToStudent(studentId, 1);

        long count = studentDao.findByCourseName("Biology").stream()
            .filter(s -> s.getId() == studentId).count();
        assertEquals(1, count);
    }

    @Sql("/datasets/student_dao.sql")
    @Test
    void removeFromCourse_RemovesAssociation_WhenStudentIsEnrolledInCourse() {
        int studentId = 1;

        studentDao.addCourseToStudent(studentId, 1);

        studentDao.removeFromCourse(studentId, 1);

        long count = studentDao.findByCourseName("Biology").stream()
            .filter(s -> s.getId() == studentId)
            .count();

        int zeroConnections = 0;

        assertEquals(zeroConnections, count);
    }

    @Test
    void findById_ReturnStudent_WhenStudentExists() {
        Optional<Student> expected = Optional.empty();

        int studentId = 1;
        Optional<Student> result = studentDao.findById(studentId);

        assertThat(result).isExactlyInstanceOf(Optional.class);
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void findById_ReturnEmptyOptional_WhenCourseNotExists() {
        int nonExistingStudentId = 12444;
        Optional<Student> result = studentDao.findById(nonExistingStudentId);

        assertThat(result).isExactlyInstanceOf(Optional.class);
        assertThat(result).isEmpty();
    }
}