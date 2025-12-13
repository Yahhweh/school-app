package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.jdbc.row.mapper.CourseRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.jdbc.JdbcTestUtils.countRowsInTable;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/course_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Import(CourseRowMapper.class)
class CourseDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CourseRowMapper courseRowMapper;
    private CourseDao courseDao;

    @BeforeEach
    void setUp() {
        courseDao = new JdbcCourseDao(jdbcTemplate, courseRowMapper);
    }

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

        boolean exists = false;
        for (Course c : courses) {
            if (c.getName().equals("Physics")) {
                exists = true;
                break;
            }
        }
        assertTrue(exists);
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
}