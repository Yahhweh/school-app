package kegly.organisation.schoolconsoleapp.runner;

import kegly.organisation.schoolconsoleapp.ui.ConsoleMenu;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
@Log4j2
public class StartupRunner implements ApplicationRunner {

    private final ConsoleMenu consoleMenu;

    public StartupRunner(ConsoleMenu consoleMenu) {
        this.consoleMenu = consoleMenu;
    }

    @Override
    public void run(ApplicationArguments args) {
        log.info("Starting console menu");
        consoleMenu.start();
    }
}