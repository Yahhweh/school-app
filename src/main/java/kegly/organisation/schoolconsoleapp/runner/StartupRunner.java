package kegly.organisation.schoolconsoleapp.runner;

import kegly.organisation.schoolconsoleapp.service.CourseService;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import kegly.organisation.schoolconsoleapp.service.datagenerator.SchoolDataFacade;
import kegly.organisation.schoolconsoleapp.ui.ConsoleMenu;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements ApplicationRunner {

    private final StudentService studentService;
    private final GroupService groupService;
    private final CourseService courseService;
    private final SchoolDataFacade facade;

    public StartupRunner(StudentService studentService,
                         GroupService groupService,
                         CourseService courseService,
                         SchoolDataFacade facade) {
        this.studentService = studentService;
        this.groupService = groupService;
        this.courseService = courseService;
        this.facade = facade;
    }

    @Override
    public void run(ApplicationArguments args) {

        facade.initializeDatabase();

        ConsoleMenu ui = new ConsoleMenu(studentService, courseService, groupService);
        ui.start();
    }
}
