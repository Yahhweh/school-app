package kegly.organisation.schoolconsoleapp.service.generations;

import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.service.implementation.GroupServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GroupsGeneratorTest {

    @Mock
    private GroupServiceImpl mockGroupServiceImpl;
    @InjectMocks
    private GroupsGenerator groupsGenerator;
    private static final int groupsAmount = 10;

    @Test
    void generate_shouldCreateExactAmountOfGroupsWithCorrectFormat() {

        groupsGenerator.generate(groupsAmount);

        verify(mockGroupServiceImpl, times(10)).addGroup(any(Group.class));
    }

    @Test
    void generate_shouldCreateNothing() {

        groupsGenerator.generate(0);
        verify(mockGroupServiceImpl, times(0)).addGroup(any(Group.class));
    }
}