package kegly.organisation.schoolconsoleapp.repository.jpa;

import kegly.organisation.schoolconsoleapp.repository.CourseRepository;
import kegly.organisation.schoolconsoleapp.repository.StudentRepository;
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

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
    classes = StudentRepository.class))
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/student_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class StudentRepositoryTest {

    @Autowired
    TestEntityManager entityManager;

    @Autowired
    private StudentRepository studentRepository;

    @MockitoBean
    private CourseRepository courseRepository;

    @Test
    void addCourseToStudent_AddsAssociation_WhenStudentNotEnrolled() {
        Group newGroup = new Group(1L, "someGroup");

        Student student = new Student(newGroup, "Tom", "Hanks");
        studentRepository.save(student);
        long studentId = student.getId();

        when(courseRepository.findById(1L)).thenReturn(Optional.of(new Course(1L, "Biology", "Description")));
        Optional<Course> course = courseRepository.findById(1L);

        student.getCourses().add(course.get());

        long count = studentRepository.findByCoursesName("Biology").stream()
            .filter(s -> s.getId() == studentId).count();
        assertEquals(1, count);
    }

}