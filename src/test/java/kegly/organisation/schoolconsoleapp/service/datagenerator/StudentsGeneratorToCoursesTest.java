package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.entity.Student;
import kegly.organisation.schoolconsoleapp.service.CourseService;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentsGeneratorToCoursesTest {

    @Mock
    private StudentService mockStudentService;
    @Mock
    private CourseService mockCourseService;
    private StudentsToCoursesGenerator studentsToCoursesGenerator;

    private static final int STUDENTS_AMOUNT = 200;
    private static final int COURSES_AMOUNT = 10;
    private static final int MIN_COURSES = 1;
    private static final int MAX_COURSES = 3;

    @BeforeEach
    void setup() {

        studentsToCoursesGenerator = new StudentsToCoursesGenerator(
            mockStudentService,
            mockCourseService,
            MIN_COURSES,
            MAX_COURSES
        );
    }

    @Test
    void generate_returnAtLeast200Connections_whenDataIsRight() {
        List<Student> mockStudents = createMockStudents(STUDENTS_AMOUNT);
        List<Course> mockCourses = createMockCourses(COURSES_AMOUNT);

        when(mockStudentService.findAllStudents()).thenReturn(mockStudents);
        when(mockCourseService.findAllCourses()).thenReturn(mockCourses);

        studentsToCoursesGenerator.generate(STUDENTS_AMOUNT);
        verify(mockStudentService, atLeast(STUDENTS_AMOUNT * MIN_COURSES))
            .enrollStudentToCourse(anyInt(), anyInt());

        verify(mockStudentService, atMost(STUDENTS_AMOUNT * MAX_COURSES))
            .enrollStudentToCourse(anyInt(), anyInt());
    }

    @Test
    void generate_stopsAtLimit_whenAmountIsLessThanTotalStudents() {
        int totalStudentsInDb = 20;
        int requestedGenerationAmount = 5;

        List<Student> students = createRealStudents(totalStudentsInDb);
        List<Course> courses = createRealCourses(COURSES_AMOUNT);

        when(mockStudentService.findAllStudents()).thenReturn(students);
        when(mockCourseService.findAllCourses()).thenReturn(courses);

        studentsToCoursesGenerator.generate(requestedGenerationAmount);

        ArgumentCaptor<Integer> studentIdCaptor = ArgumentCaptor.forClass(Integer.class);
        verify(mockStudentService, atLeastOnce()).enrollStudentToCourse(studentIdCaptor.capture(), anyInt());

        long uniqueStudentsProcessed = studentIdCaptor.getAllValues().stream()
            .distinct()
            .count();

        assertEquals(requestedGenerationAmount, uniqueStudentsProcessed);
    }

    @Test
    void generate_doesNothing_whenNoCourses() {
        when(mockStudentService.findAllStudents()).thenReturn(createRealStudents(5));
        when(mockCourseService.findAllCourses()).thenReturn(Collections.emptyList());

        studentsToCoursesGenerator.generate(10);

        verify(mockStudentService, never()).enrollStudentToCourse(anyInt(), anyInt());
    }

    @Test
    void generate_doesNothing_whenNoStudents() {
        when(mockStudentService.findAllStudents()).thenReturn(Collections.emptyList());
        when(mockCourseService.findAllCourses()).thenReturn(createRealCourses(5));

        studentsToCoursesGenerator.generate(10);

        verify(mockStudentService, never()).enrollStudentToCourse(anyInt(), anyInt());
    }

    private List<Student> createRealStudents(int count) {
        return IntStream.rangeClosed(1, count)
            .mapToObj(i -> {
                Student s = new Student(new Group(1, "Group11"), "Student", "Number" + i);
                s.setId(i);
                return s;
            })
            .collect(Collectors.toList());
    }

    private List<Course> createRealCourses(int count) {
        return IntStream.rangeClosed(1, count)
            .mapToObj(i -> {
                Course c = new Course(i, "Course" + i, "Desc");
                c.setId(i);
                return c;
            })
            .collect(Collectors.toList());
    }

    private List<Student> createMockStudents(int count) {
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Student s = mock(Student.class);
            when(s.getId()).thenReturn(i + 1);
            students.add(s);
        }
        return students;
    }

    private List<Course> createMockCourses(int count) {
        List<Course> courses = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Course c = mock(Course.class);
            when(c.getId()).thenReturn(i + 1);
            courses.add(c);
        }
        return courses;
    }
}