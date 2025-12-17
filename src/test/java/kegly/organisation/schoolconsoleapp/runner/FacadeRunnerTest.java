package kegly.organisation.schoolconsoleapp.runner;


import kegly.organisation.schoolconsoleapp.service.datagenerator.SchoolDataFacade;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.ApplicationArguments;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FacadeRunnerTest {

    @Mock
    private SchoolDataFacade schoolDataFacade;
    @Mock
    private ApplicationArguments applicationArguments;
    @InjectMocks
    private FacadeRunner facadeRunner;

    @Test
    void run_callSchoolDataFacadeMethod_WhenCalling() {
        facadeRunner.run(applicationArguments);
        verify(schoolDataFacade).initializeDatabase();
    }
}