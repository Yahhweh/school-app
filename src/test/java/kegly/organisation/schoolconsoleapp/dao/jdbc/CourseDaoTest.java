package kegly.organisation.schoolconsoleapp.dao.jdbc;

import jakarta.persistence.EntityManager;
import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.jdbc.Sql;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
    classes = JPACourseDao.class))
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/course_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class CourseDaoTest {

    @Autowired
    private EntityManager entityManager;
    @Autowired
    private CourseDao courseDao;

    @Test
    void findAll_ReturnsAllCourses_WhenDataExists() {
        List<Course> result = courseDao.findAll();

        int expected = entityManager.createQuery("SELECT COUNT(c) FROM Course c", Long.class)
            .getSingleResult()
            .intValue();

        assertThat(result.size()).isEqualTo(expected);
    }

    @Test
    void save_PersistsCourse_WhenCourseIsNew() {
        Course newCourse = new Course("Physics", "Physics Description");

        courseDao.save(newCourse);

        List<Course> courses = courseDao.findAll();

        int expected = entityManager.createQuery("SELECT COUNT(c) FROM Course c", Long.class)
            .getSingleResult()
            .intValue();
        assertEquals(expected, courses.size());

        long count = entityManager.createQuery("SELECT COUNT(c) FROM Course c WHERE c.name = :name", Long.class)
            .setParameter("name", newCourse.getName())
            .getSingleResult();
        int newCoursesAmount = 1;

        assertThat(count).isEqualTo(newCoursesAmount);
    }

    @Test
    void findByStudentId_ReturnsCourses_WhenStudentHasEnrollments() {
        Course expected1 = new Course(11, "Biology", "Basic Biology");
        Course expected2 = getCourseEntity();

        List<Course> expectedResult = List.of(expected1, expected2);

        List<Course> result = courseDao.findByStudentId(100);

        result.sort(Comparator.comparing(Course::getName));

        assertThat(expectedResult).isEqualTo(result);
    }

    @Test
    void findByName_ReturnCourse_WhenCourseExists() {
        Course expected = getCourseEntity();

        Optional<Course> result = courseDao.findByName("Math");

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(expected);
    }

    @Test
    void findByName_ReturnEmptyOptional_WhenCourseNotExists() {
        Optional<Course> result = courseDao.findByName("Physics");

        assertThat(result).isExactlyInstanceOf(Optional.class);
        assertThat(result).isEmpty();
    }

    private Course getCourseEntity() {
        return new Course(10, "Math", "Algebra and Geometry");
    }
}