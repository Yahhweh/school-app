package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@Log4j2
public class GroupsGenerator implements DataGenerator {

    private final static int ALPHABET_SIZE = 26;
    private final static int RANDOM_NUMBER_LIMIT = 10;

    private final GroupService groupService;

    public GroupsGenerator(GroupService groupService) {
        this.groupService = groupService;
    }

    @Override
    public void generate(int amount) {
        log.info("Generating groups...");
        for (int i = 0; i < amount; i++) {
            Group group = new Group(generateGroupName());
            groupService.createGroup(group);
        }
    }

    private String generateGroupName() {
        Random random = new Random();

        char ch1 = (char) ('A' + random.nextInt(ALPHABET_SIZE));
        char ch2 = (char) ('A' + random.nextInt(ALPHABET_SIZE));

        return ch1 + "" + ch2 + "-" + random.nextInt(RANDOM_NUMBER_LIMIT) + random.nextInt(RANDOM_NUMBER_LIMIT);
    }
}
