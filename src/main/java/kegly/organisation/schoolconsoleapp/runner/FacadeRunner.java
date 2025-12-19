package kegly.organisation.schoolconsoleapp.runner;

import kegly.organisation.schoolconsoleapp.service.datagenerator.SchoolDataFacade;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class FacadeRunner implements ApplicationRunner {

    private final SchoolDataFacade schoolDataFacade;

    public FacadeRunner(SchoolDataFacade schoolDataFacade) {
        this.schoolDataFacade = schoolDataFacade;
    }

    @Override
    public void run(ApplicationArguments args) {
        schoolDataFacade.initializeDatabase();
    }
}
