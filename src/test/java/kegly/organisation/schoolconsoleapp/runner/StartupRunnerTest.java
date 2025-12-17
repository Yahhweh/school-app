package kegly.organisation.schoolconsoleapp.runner;

import kegly.organisation.schoolconsoleapp.service.CourseService;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import kegly.organisation.schoolconsoleapp.service.datagenerator.SchoolDataFacade;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.ApplicationArguments;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class StartupRunnerTest {

    @Mock
    private StudentService studentService;

    @Mock
    private GroupService groupService;

    @Mock
    private CourseService courseService;

    @Mock
    private SchoolDataFacade facade;

    @Mock
    private ApplicationArguments args;

    @Test
    void run_shouldInitializeDatabase() {
        StartupRunner runner = new StartupRunner(studentService, groupService, courseService, facade);

        runner.run(args);

        verify(facade, times(1)).initializeDatabase();
    }
}