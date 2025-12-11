package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CourseDaoTest extends AbstractDaoTest {

    private static final String SQL_DATA = "datasets/course_dao.sql";

    private CourseDao courseDao;

    @BeforeEach
    void setUp() {
        courseDao = new JdbcCourseDao(connectionProvider);
    }

    @Test
    void findAll_ReturnsEmptyList_WhenNoCoursesExist() {
        List<Course> result = courseDao.findAll();

        assertThat(result).isEqualTo(List.of());
    }

    @Test
    void save_PersistsCourse_WhenCourseIsNew() {
        Course newCourse = new Course("Physics", "Physics Description");

        courseDao.save(newCourse);

        List<Course> courses = courseDao.findAll();
        assertThat(courses).contains(newCourse);

    }

    @Test
    void findByStudentId_ReturnsCourses_WhenStudentHasEnrollments() throws SQLException {
        initializer.runScript(connectionProvider.getConnection(), SQL_DATA);

        Course expected1 = new Course(11, "Biology", "Basic Biology");
        Course expected2 = new Course(10, "Math", "Algebra and Geometry");

        List<Course> expectedResult = List.of(expected1, expected2);
        List<Course> result = courseDao.findByStudentId(100);

        result.sort(Comparator.comparing(Course::getName));

        assertThat(expectedResult).isEqualTo(result);
    }
}