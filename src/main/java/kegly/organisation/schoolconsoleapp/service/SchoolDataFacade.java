package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolDataFacade {

    private static final int COURSE_AMOUNT = 10;
    private static final int GROUPS_AMOUNT = 10;
    private static final int STUDENT_AMOUNT = 200;

    private final CourseGenerator courseGenerator;
    private final GroupsGenerator groupsGenerator;
    private final StudentsGenerator studentsGenerator;
    private final StudentsToCoursesGenerator studentsToCoursesGenerator;

    private final StudentDao studentDao;
    private final GroupDao groupDao;

    public SchoolDataFacade(CourseGenerator courseGenerator,
                            GroupsGenerator groupsGenerator,
                            StudentsGenerator studentsGenerator,
                            StudentsToCoursesGenerator studentsToCoursesGenerator,
                            StudentDao studentDao,
                            GroupDao groupDao) {
        this.courseGenerator = courseGenerator;
        this.groupsGenerator = groupsGenerator;
        this.studentsGenerator = studentsGenerator;
        this.studentsToCoursesGenerator = studentsToCoursesGenerator;
        this.studentDao = studentDao;
        this.groupDao = groupDao;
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

    public List<Group> findGroupsWithLessOrEqualStudents(int count) {
        return groupDao.findWithLessOrEqualStudents(count);
    }

    public List<Student> findByCourseName(String courseName) {
        return studentDao.findByCourseName(courseName);
    }

    public void addNewStudent(String firstName, String lastName, Integer groupId) {
        studentDao.save(new Student(groupId, firstName, lastName));
    }

    public void deleteStudentById(int studentId) {
        studentDao.deleteById(studentId);
    }

    public void addStudentToCourse(int studentId, int courseId) {
        studentDao.addCourseToStudent(studentId, courseId);
    }

    public void removeStudentFromCourse(int studentId, int courseId) {
        studentDao.removeFromCourse(studentId, courseId);
    }
}