package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.dao.jdbc.row.mapper.StudentRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/student_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Import(StudentRowMapper.class)
class StudentDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private StudentRowMapper studentRowMapper;
    private StudentDao studentDao;

    @BeforeEach
    void setUp() {
        studentDao = new JdbcStudentDao(jdbcTemplate, studentRowMapper);
    }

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
    void removeFromCourse_RemovesAssociation_WhenStudentIsEnrolledInCourse() {
        Student student = new Student(1, "Tom", "Hanks");
        studentDao.save(student);
        int studentId = student.getId();

        studentDao.addCourseToStudent(studentId, 1);

        studentDao.removeFromCourse(studentId, 1);

        long count = studentDao.findByCourseName("Biology").stream()
            .filter(s -> s.getId() == studentId)
            .count();

        assertEquals(0, count);
    }
}