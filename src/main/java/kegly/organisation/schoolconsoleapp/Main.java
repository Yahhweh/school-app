package kegly.organisation.schoolconsoleapp;

import kegly.organisation.schoolconsoleapp.service.SchoolDataFacade;
import kegly.organisation.schoolconsoleapp.ui.ConsoleMenu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        var context = SpringApplication.run(Main.class, args);

        SchoolDataFacade facade = context.getBean(SchoolDataFacade.class);

        facade.initializeDatabase();

        ConsoleMenu ui = new ConsoleMenu(facade);
        ui.start();
    }
}