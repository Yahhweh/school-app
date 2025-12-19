package kegly.organisation.schoolconsoleapp.runner;

import kegly.organisation.schoolconsoleapp.ui.ConsoleMenu;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.DefaultApplicationArguments;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class StartupRunnerTest {

    @Mock
    private ConsoleMenu consoleMenu;

    @Test
    void run_startsConsoleMenu_whenApplicationStarts() {
        ApplicationArguments args = new DefaultApplicationArguments();
        StartupRunner runner = new StartupRunner(consoleMenu);

        runner.run(args);

        verify(consoleMenu).start();
    }
}