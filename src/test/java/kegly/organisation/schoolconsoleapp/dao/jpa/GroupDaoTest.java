package kegly.organisation.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
    classes = GroupDao.class))
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(
    scripts = {"/datasets/group_dao.sql"},
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class GroupDaoTest {

    @Autowired
    private GroupDao groupDao;

    @Test
    void findWithLessOrEqualStudents_ReturnsMatchingGroups() {
        List<Group> expected = List.of(new Group(2L, "Group B"));

        List<Group> result = groupDao.findWithLessOrEqualStudents(1);

        assertThat(result).isEqualTo(expected);
    }
}