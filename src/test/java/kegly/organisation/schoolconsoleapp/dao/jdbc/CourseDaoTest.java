package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.jdbc.rowmapper.CourseRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.jdbc.JdbcTestUtils.countRowsInTable;
import static org.springframework.test.jdbc.JdbcTestUtils.countRowsInTableWhere;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/course_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Import({JdbcCourseDao.class, CourseRowMapper.class})
class CourseDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CourseDao courseDao;

    @Test
    void findAll_ReturnsAllCourses_WhenDataExists() {
        List<Course> result = courseDao.findAll();

        int expected = countRowsInTable(jdbcTemplate, "courses");

        assertThat(result.size()).isEqualTo(expected);
    }

    @Test
    void save_PersistsCourse_WhenCourseIsNew() {
        Course newCourse = new Course("Physics", "Physics Description");

        courseDao.save(newCourse);

        List<Course> courses = courseDao.findAll();

        int expected = countRowsInTable(jdbcTemplate, "courses");
        assertEquals(expected, courses.size());

        int count = countRowsInTableWhere(jdbcTemplate, "courses", "course_name = '" + newCourse.getName() + "'");
        int newCoursesAmount = 1;

        assertThat(count).isEqualTo(newCoursesAmount);
    }

    @Test
    void findByStudentId_ReturnsCourses_WhenStudentHasEnrollments() {
        Course expected1 = new Course(11, "Biology", "Basic Biology");
        Course expected2 = new Course(10, "Math", "Algebra and Geometry");

        List<Course> expectedResult = List.of(expected1, expected2);

        List<Course> result = courseDao.findByStudentId(100);

        result.sort(Comparator.comparing(Course::getName));

        assertThat(expectedResult).isEqualTo(result);
    }

    @Test
    void findByName_ReturnCourse_WhenCourseExists() {
        Optional<Course> expected = Optional.of(new Course(10, "Math", "Algebra and Geometry"));

        Optional<Course> result = courseDao.findByName("Math");

        assertThat(result).isExactlyInstanceOf(Optional.class);
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void findByName_ReturnEmptyOptional_WhenCourseNotExists() {
        Optional<Course> result = courseDao.findByName("Physics");

        assertThat(result).isExactlyInstanceOf(Optional.class);
        assertThat(result).isEmpty();
    }
}