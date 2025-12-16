package kegly.organisation.schoolconsoleapp;

import kegly.organisation.schoolconsoleapp.service.CourseService;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import kegly.organisation.schoolconsoleapp.service.generations.SchoolDataFacade;
import kegly.organisation.schoolconsoleapp.ui.ConsoleMenu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        var context = SpringApplication.run(Main.class, args);
        var studentService = context.getBean(StudentService.class);
        var groupService = context.getBean(GroupService.class);
        var courseService = context.getBean(CourseService.class);

        SchoolDataFacade facade = context.getBean(SchoolDataFacade.class);

        facade.initializeDatabase();

        ConsoleMenu ui = new ConsoleMenu(studentService, courseService, groupService);
        ui.start();
    }
}