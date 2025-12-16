package kegly.organisation.schoolconsoleapp.service.generations;

import org.springframework.stereotype.Service;

@Service
public class SchoolDataFacade {

    private static final int COURSE_AMOUNT = 10;
    private static final int GROUPS_AMOUNT = 10;
    private static final int STUDENT_AMOUNT = 200;

    private final CourseGenerator courseGenerator;
    private final GroupsGenerator groupsGenerator;
    private final StudentsGenerator studentsGenerator;
    private final StudentsToCoursesGenerator studentsToCoursesGenerator;

    public SchoolDataFacade(CourseGenerator courseGenerator,
                            GroupsGenerator groupsGenerator,
                            StudentsGenerator studentsGenerator,
                            StudentsToCoursesGenerator studentsToCoursesGenerator) {
        this.courseGenerator = courseGenerator;
        this.groupsGenerator = groupsGenerator;
        this.studentsGenerator = studentsGenerator;
        this.studentsToCoursesGenerator = studentsToCoursesGenerator;
    }

    public void initializeDatabase() {
        System.out.println("Initializing database schema");
        System.out.println("Generating data");

        courseGenerator.generate(COURSE_AMOUNT);
        groupsGenerator.generate(GROUPS_AMOUNT);
        studentsGenerator.generate(STUDENT_AMOUNT);

        studentsGenerator.assignRandomGroups(10, 30);

        studentsToCoursesGenerator.generate(STUDENT_AMOUNT);

        System.out.println("Data initialization completed.\n");
    }
}