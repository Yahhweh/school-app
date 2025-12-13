package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.dao.jdbc.row.mapper.GroupRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.jdbc.JdbcTestUtils.countRowsInTable;

@JdbcTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/group_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Import(JdbcGroupDao.class)
class GroupDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private GroupRowMapper groupRowMapper;
    @Autowired
    private GroupDao groupDao;

    @BeforeEach
    void setUp() {
        groupDao = new JdbcGroupDao(jdbcTemplate, groupRowMapper);
    }

    @Test
    void findAll_ReturnsAllGroups_WhenDataExists() {
        List<Group> result = groupDao.findAll();

        int expected = countRowsInTable(jdbcTemplate, "groups");
        assertThat(result.size()).isEqualTo(expected);
    }

    @Test
    void save_PersistsGroup_WhenGroupIsNew() {
        String testGroupName = "TEST-GROUP";
        Group newGroup = new Group(testGroupName);

        groupDao.save(newGroup);

        int expected = countRowsInTable(jdbcTemplate, "groups");

        List<Group> result = groupDao.findAll();

        assertEquals(expected, result.size());

        boolean exists = false;
        for (Group c : result) {
            if (c.getName().equals("TEST-GROUP")) {
                exists = true;
                break;
            }
        }
        assertTrue(exists);
    }

    @Test
    void findWithLessOrEqualStudents_ReturnsMatchingGroups() {
        List<Group> expected = List.of(new Group(2, "Group B"),
            new Group(300, "Science Group"),
            new Group(100, "Math Group"));

        List<Group> result = groupDao.findWithLessOrEqualStudents(1);

        assertThat(result).isEqualTo(expected);
    }
}