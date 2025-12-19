package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GroupsGeneratorTest {

    @Mock
    private GroupService mockGroupService;
    @InjectMocks
    private GroupsGenerator groupsGenerator;
    private static final int groupsAmount = 10;

    @Test
    void generate_shouldCreateExactAmountOfGroupsWithCorrectFormat() {

        groupsGenerator.generate(groupsAmount);

        verify(mockGroupService, times(10)).createGroup(any(Group.class));
    }

    @Test
    void generate_shouldCreateNothing() {

        groupsGenerator.generate(0);
        verify(mockGroupService, times(0)).createGroup(any(Group.class));
    }
}