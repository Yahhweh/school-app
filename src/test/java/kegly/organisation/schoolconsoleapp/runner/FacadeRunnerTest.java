package kegly.organisation.schoolconsoleapp.runner;


import kegly.organisation.schoolconsoleapp.service.datagenerator.SchoolDataFacade;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.DefaultApplicationArguments;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FacadeRunnerTest {

    @Mock
    private SchoolDataFacade schoolDataFacade;
    @InjectMocks
    private FacadeRunner facadeRunner;

    @Test
    void run_callSchoolDataFacadeMethod_WhenCalling() {
        ApplicationArguments applicationArguments = new DefaultApplicationArguments();
        facadeRunner.run(applicationArguments);
        verify(schoolDataFacade).initializeDatabase();
    }
}