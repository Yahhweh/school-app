package kegly.organisation.schoolconsoleapp.dao.jdbc;

import jakarta.persistence.EntityManager;
import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.jdbc.JdbcTestUtils.countRowsInTable;
import static org.springframework.test.jdbc.JdbcTestUtils.countRowsInTableWhere;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
    classes = JPAGroupDao.class))
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/group_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class GroupDaoTest {

    @Autowired
    private EntityManager entityManager;
    @Autowired
    private GroupDao groupDao;

    @Test
    void findAll_ReturnsAllGroups_WhenDataExists() {
        List<Group> result = groupDao.findAll();

        int expected = entityManager.createQuery("SELECT COUNT(c) FROM Group c", Long.class)
            .getSingleResult()
            .intValue();
        assertThat(result.size()).isEqualTo(expected);
    }

    @Test
    void save_PersistsGroup_WhenGroupIsNew() {
        String testGroupName = "TEST-GROUP";
        Group newGroup = new Group(testGroupName);

        groupDao.save(newGroup);

        Long expected = entityManager.createQuery("SELECT COUNT(g) FROM Group g", Long.class)
            .getSingleResult();

        List<Group> result = groupDao.findAll();

        assertThat(result.size()).isEqualTo(expected.intValue());

        Long countSpecific = entityManager.createQuery(
                "SELECT COUNT(g) FROM Group g WHERE g.name = :name", Long.class)
            .setParameter("name", testGroupName)
            .getSingleResult();

        assertThat(countSpecific).isEqualTo(1L);
    }

    @Test
    void findWithLessOrEqualStudents_ReturnsMatchingGroups() {
        List<Group> expected = List.of(new Group(2, "Group B"));

        List<Group> result = groupDao.findWithLessOrEqualStudents(1);

        assertThat(result).isEqualTo(expected);
    }
}