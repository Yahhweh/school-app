package kegly.organisation.schoolconsoleapp.repository.jpa;

import jakarta.persistence.EntityManager;
import kegly.organisation.schoolconsoleapp.repository.CourseRepository;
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
    classes = CourseRepository.class))
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/course_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class CourseMapperTest {

    @Autowired
    private EntityManager entityManager;
    @Autowired
    private CourseRepository courseRepository;

    @Test
    void findByStudentId_ReturnsCourses_WhenStudentHasEnrollments() {
        Course expected1 = new Course(11L, "Biology", "Basic Biology");
        Course expected2 = getCourseEntity();

        List<Course> expectedResult = List.of(expected1, expected2);

        List<Course> result = courseRepository.findByStudentId(100);

        result.sort(Comparator.comparing(Course::getName));

        assertThat(expectedResult).isEqualTo(result);
    }

    @Test
    void findByName_ReturnCourse_WhenCourseExists() {
        Course expected = getCourseEntity();

        Optional<Course> result = courseRepository.findByName("Math");

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(expected);
    }

    @Test
    void findByName_ReturnEmptyOptional_WhenCourseNotExists() {
        Optional<Course> result = courseRepository.findByName("Physics");

        assertThat(result).isEmpty();
    }


    private Course getCourseEntity() {
        return new Course(10L, "Math", "Algebra and Geometry");
    }
}