package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.dao.jdbc.rowmapper.GroupRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class JdbcGroupDao implements GroupDao {

    private static final String FIND_ALL_SQL = "SELECT * FROM groups";
    private static final String SAVE_SQL = "INSERT INTO groups(group_name) VALUES(?)";

    private static final String FIND_WITH_LESS_OR_EQUAL_STUDENTS_SQL = """
        SELECT g.group_id, g.group_name
        FROM groups g
        LEFT JOIN students s ON g.group_id = s.group_id
        GROUP BY g.group_id, g.group_name
        HAVING COUNT(s.student_id) <= ?
        """;

    private final JdbcTemplate jdbcTemplate;

    private final GroupRowMapper groupRowMapper;

    public JdbcGroupDao(JdbcTemplate jdbcTemplate, GroupRowMapper groupRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.groupRowMapper = groupRowMapper;
    }

    @Override
    public List<Group> findAll() {
        try {
            return jdbcTemplate
                .query(FIND_ALL_SQL, groupRowMapper);

        } catch (DataAccessException e) {
            throw new DaoException("Failed to find all groups", e);
        }
    }

    @Override
    public void save(Group group) {
        try {
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(con -> {
                PreparedStatement preparedStatement = con.prepareStatement(SAVE_SQL, new String[]{"group_id"});
                preparedStatement.setString(1, group.getName());
                return preparedStatement;
            }, keyHolder);

            if (keyHolder.getKey() != null) {
                group.setId(keyHolder.getKey().intValue());
            }
        } catch (DataAccessException e) {
            throw new DaoException("Failed to save group: " + group.getName(), e);
        }
    }

    @Override
    public List<Group> findWithLessOrEqualStudents(int count) {
        try {
            return jdbcTemplate.query(
                FIND_WITH_LESS_OR_EQUAL_STUDENTS_SQL, groupRowMapper, count);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find groups with <= count: " + count + " students", e);
        }
    }
}