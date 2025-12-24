package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SchoolDataFacadeTest {

    private static final int COURSE_AMOUNT = 10;
    private static final int GROUPS_AMOUNT = 10;
    private static final int STUDENT_AMOUNT = 200;

    private static final int MIN_STUDENTS_IN_GROUP = 10;
    private static final int MAX_STUDENTS_IN_GROUP = 30;

    @Mock
    private CourseGenerator courseGenerator;

    @Mock
    private GroupsGenerator groupsGenerator;

    @Mock
    private StudentsGenerator studentsGenerator;

    @Mock
    private StudentsToCoursesGenerator studentsToCoursesGenerator;

    @Mock
    private StudentService studentService;

    @InjectMocks
    private SchoolDataFacade schoolDataFacade;

    @Test
    void initializeDatabase_callAllGeneratorsWithCorrectParameters_WhenDatabaseIsInitialized() {
        when(studentService.findAllStudents()).thenReturn(Collections.emptyList());

        schoolDataFacade.initializeDatabase();
        verify(courseGenerator).generate(COURSE_AMOUNT);
        verify(groupsGenerator).generate(GROUPS_AMOUNT);
        verify(studentsGenerator).generate(STUDENT_AMOUNT);

        verify(studentsGenerator).assignRandomGroups(MIN_STUDENTS_IN_GROUP, MAX_STUDENTS_IN_GROUP);
        verify(studentsToCoursesGenerator).generate(STUDENT_AMOUNT);
    }
}