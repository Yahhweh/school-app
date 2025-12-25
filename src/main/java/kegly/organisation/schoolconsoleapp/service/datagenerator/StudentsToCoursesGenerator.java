package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Student;
import kegly.organisation.schoolconsoleapp.service.CourseService;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@Log4j2
public class StudentsToCoursesGenerator implements DataGenerator {

    private final StudentService studentService;
    private final CourseService courseService;
    private final int minCoursesPerStudent;
    private final int maxCoursesPerStudent;
    private final Random random;

    public StudentsToCoursesGenerator(StudentService studentService,
                                      CourseService courseService,
                                      @Value("${course.generator.min-courses}") int minCoursesPerStudent,
                                      @Value("${course.generator.max-courses}") int maxCoursesPerStudent) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.minCoursesPerStudent = minCoursesPerStudent;
        this.maxCoursesPerStudent = maxCoursesPerStudent;
        this.random = new Random();
    }

    @Override
    public void generate(int amount) {
        log.info("Generating students to courses...");
        List<Student> students = studentService.findAllStudents();
        List<Course> allCourses = courseService.findAllCourses();

        if (students.isEmpty() || allCourses.isEmpty()) {
            log.warn("Seeding aborted: No students or courses found in database.");
            return;
        }

        List<Integer> allCourseIds = allCourses.stream()
            .map(Course::getId)
            .collect(Collectors.toList());

        int limit = Math.min(amount, students.size());

        for (int i = 0; i < limit; i++) {
            Student student = students.get(i);
            int quantityCourses = random.nextInt(maxCoursesPerStudent - minCoursesPerStudent + 1) + minCoursesPerStudent;

            assignCourses(student.getId(), quantityCourses, allCourseIds);
        }
    }

    private void assignCourses(int studentId, int quantityCourses, List<Integer> sourceCourseIds) {
        List<Integer> availableIds = new ArrayList<>(sourceCourseIds);

        for (int j = 0; j < quantityCourses; j++) {
            if (availableIds.isEmpty()) {
                break;
            }

            int randomIndex = random.nextInt(availableIds.size());
            Integer courseId = availableIds.get(randomIndex);

            availableIds.remove(randomIndex);

            studentService.enrollStudentToCourse(studentId, courseId);
        }
    }
}