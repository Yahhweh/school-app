package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class GroupDaoTest extends AbstractDaoTest {

    private static final String SQL_DATA = "datasets/group_dao.sql";

    private GroupDao groupDao;

    @BeforeEach
    void setUp() {
        this.groupDao = new JdbcGroupDao(super.connectionProvider);
    }

    @Test
    void findAll_ReturnsEmptyList_WhenNoGroupsExist() {
        List<Group> result = groupDao.findAll();

        assertThat(result).isEqualTo(List.of());
    }

    @Test
    void save_PersistsGroup_WhenGroupIsNew() {
        String testGroupName = "TEST-" + System.currentTimeMillis();
        Group newGroup = new Group(testGroupName);

        List<Group> expected = List.of(new Group(1, testGroupName));

        groupDao.save(newGroup);

        List<Group> result = groupDao.findAll();

        assertThat(expected).isEqualTo(result);
        assertThat(result.get(0).getName()).isInstanceOf(String.class);
    }

    @Test
    void findWithLessOrEqualStudents_ReturnsMatchingGroups() throws SQLException {
        initializer.runScript(connectionProvider.getConnection(), SQL_DATA);

        Group expected = new Group(200, "Group B");

        List<Group> result = groupDao.findWithLessOrEqualStudents(1);

        assertThat(result).isEqualTo(List.of(expected));

    }
}