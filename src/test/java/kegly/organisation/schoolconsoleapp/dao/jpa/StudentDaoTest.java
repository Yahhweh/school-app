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
    void addCourseToStudent_AddsAssociation_WhenStudentNotEnrolled() {
        Group newGroup = new Group(1L, "someGroup");

        Student student = new Student(newGroup, "Tom", "Hanks");
        studentDao.save(student);
        long studentId = student.getId();

        when(courseDao.findById(1L)).thenReturn(Optional.of(new Course(1L, "Biology", "Description")));
        Optional<Course> course = courseDao.findById(1L);

        student.getCourses().add(course.get());

        long count = studentDao.findByCoursesName("Biology").stream()
            .filter(s -> s.getId() == studentId).count();
        assertEquals(1, count);
    }

}