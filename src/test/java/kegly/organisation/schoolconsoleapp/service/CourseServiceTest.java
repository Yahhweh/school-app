package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.shaded.org.checkerframework.checker.units.qual.C;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest(classes = CourseService.class)
class CourseServiceTest {

    @MockitoBean
    CourseDao courseDao;

    @Autowired
    CourseService courseService;

    @Test
    void getAllCourses_shouldReturnCoursesList_whenCoursesExist() {
        Course course = getCourseEntity();

        when(courseDao.findAll()).thenReturn(List.of(course));

        assertThat(courseService.findAllCourses()).isEqualTo(List.of(course));
    }

    @Test
    void createCourse_shouldSaveCourse_whenCourseProvided() {
        Course course = getCourseEntity();

        courseService.createCourse(course);

        verify(courseDao).save(course);
    }

    @Test
    void findCoursesByStudentId_shouldReturnCourses_whenStudentHasCourses() {
        int studentId = 1;
        Course course = getCourseEntity();

        when(courseDao.findByStudentId(studentId)).thenReturn(List.of(course));

        List<Course> result = courseService.findGroupsByStudentId(studentId);

        assertThat(result).isEqualTo(List.of(course));
        verify(courseDao).findByStudentId(studentId);
    }

    @Test
    void findCourseByName_shouldReturnCourse_whenNameExists() {
        String name = "Math1";
        Optional<Course> course = Optional.of(getCourseEntity());

        when(courseDao.findByName(name)).thenReturn(course);

        Optional<Course> result = courseService.findGroupsByName(name);

        assertThat(result).isEqualTo(course);
        verify(courseDao).findByName(name);
    }

    @Test
    void findCourse_returnCourse_whenCourseExists(){
        int courseId = 1;
        Course expected = new Course(courseId, "Math1", "Math Description1");

        when(courseDao.findById(courseId)).thenReturn(Optional.of(expected));

        assertThat(courseService.findCourse(courseId))
            .isPresent()
            .isEqualTo(expected);
    }

    private Course getCourseEntity() {
        return new Course("Math1", "Math Description1");
    }
}