package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.service.StudentService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class SchoolDataFacade {

    private static final int COURSE_AMOUNT = 10;
    private static final int GROUPS_AMOUNT = 10;
    private static final int STUDENT_AMOUNT = 200;

    private static final int MIN_STUDENTS_IN_GROUP = 10;
    private static final int MAX_STUDENTS_IN_GROUP = 30;

    private final CourseGenerator courseGenerator;
    private final GroupsGenerator groupsGenerator;
    private final StudentsGenerator studentsGenerator;
    private final StudentsToCoursesGenerator studentsToCoursesGenerator;
    private final StudentService studentService;

    public SchoolDataFacade(CourseGenerator courseGenerator,
                            GroupsGenerator groupsGenerator,
                            StudentsGenerator studentsGenerator,
                            StudentsToCoursesGenerator studentsToCoursesGenerator,
                            StudentService studentService) {
        this.courseGenerator = courseGenerator;
        this.groupsGenerator = groupsGenerator;
        this.studentsGenerator = studentsGenerator;
        this.studentsToCoursesGenerator = studentsToCoursesGenerator;
        this.studentService = studentService;
    }

    public void initializeDatabase() {
        if (!studentService.findAllStudents().isEmpty()) {
            log.info("Database already has data. Skipping initialization part...");
            return;
        }

        log.info("Generating data");

        courseGenerator.generate(COURSE_AMOUNT);
        groupsGenerator.generate(GROUPS_AMOUNT);
        studentsGenerator.generate(STUDENT_AMOUNT);

        studentsGenerator.assignRandomGroups(MIN_STUDENTS_IN_GROUP, MAX_STUDENTS_IN_GROUP);

        studentsToCoursesGenerator.generate(STUDENT_AMOUNT);

        log.info("Data initialization completed.");
    }
}