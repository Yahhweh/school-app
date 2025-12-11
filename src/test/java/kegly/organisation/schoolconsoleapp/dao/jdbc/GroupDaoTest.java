package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/group_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class GroupDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private GroupDao groupDao;

    @BeforeEach
    void setUp() {
        groupDao = new JdbcGroupDao(jdbcTemplate);
    }

    @Test
    void findAll_ReturnsAllGroups_WhenDataExists() {
        List<Group> result = groupDao.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void save_PersistsGroup_WhenGroupIsNew() {
        String testGroupName = "TEST-GROUP";
        Group newGroup = new Group(testGroupName);

        groupDao.save(newGroup);

        List<Group> expected = List.of(
            new Group(1, "Group A"),
            new Group(2, "Group B"),
            new Group(3, testGroupName)
        );

        List<Group> result = groupDao.findAll();

        assertEquals(expected, result);
    }

    @Test
    void findWithLessOrEqualStudents_ReturnsMatchingGroups() {
        List<Group> expected = List.of(new Group(2, "Group B"));

        List<Group> result = groupDao.findWithLessOrEqualStudents(1);

        assertEquals(expected, result);
    }
}