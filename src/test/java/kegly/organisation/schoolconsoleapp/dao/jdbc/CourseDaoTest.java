package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/course_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class CourseDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private CourseDao courseDao;

    @BeforeEach
    void setUp() {
        courseDao = new JdbcCourseDao(jdbcTemplate);
    }

    @Test
    void findAll_ReturnsAllCourses_WhenDataExists() {
        List<Course> result = courseDao.findAll();

        assertEquals(3, result.size());
    }

    @Test
    void save_PersistsCourse_WhenCourseIsNew() {
        Course newCourse = new Course("Physics", "Physics Description");

        courseDao.save(newCourse);

        List<Course> courses = courseDao.findAll();

        assertEquals(4, courses.size());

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

        List<Course> expectedResult = new ArrayList<>();
        expectedResult.add(expected1);
        expectedResult.add(expected2);

        List<Course> result = courseDao.findByStudentId(100);

        result.sort(Comparator.comparing(Course::getName));
        expectedResult.sort(Comparator.comparing(Course::getName));

        assertEquals(expectedResult.size(), result.size());

        for (int i = 0; i < result.size(); i++) {
            assertEquals(expectedResult.get(i).getName(), result.get(i).getName());
            assertEquals(expectedResult.get(i).getDescription(), result.get(i).getDescription());
        }
    }
}