package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest(classes = GroupService.class)
class GroupServiceTest {

    @MockitoBean
    private GroupDao groupDao;
    @Autowired
    private GroupService groupService;

    @Test
    void findGroupsWithLessOrEqualStudents_returnGroupsList_whenCountIsProvided() {
        int count = 15;
        List<Group> expected = Collections.singletonList(getGroupEntity());

        when(groupDao.findWithLessOrEqualStudents(count)).thenReturn(expected);

        List<Group> result = groupService.findGroupsWithLessOrEqualStudents(count);

        verify(groupDao).findWithLessOrEqualStudents(count);

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void findAllGroups_returnGroupsList_whenDataIsGiven() {
        List<Group> groups = List.of(getGroupEntity());

        when(groupDao.findAll()).thenReturn(groups);

        assertThat(groupService.findAllGroups()).isEqualTo(groups);
        verify(groupDao).findAll();
    }

    @Test
    void createGroup_shouldSaveGroup_whenGroupProvided() {
        Group newGroup = getGroupEntity();

        groupService.createGroup(newGroup);

        verify(groupDao).save(newGroup);
    }

    private Group getGroupEntity() {
        return new Group(1L, "Group A");
    }
}