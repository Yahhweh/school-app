package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.jdbc.row.mapper.CourseRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class JdbcCourseDao implements CourseDao {

    private static final String FIND_COURSES_BY_STUDENT_ID_SQL = """
        SELECT c.course_id, c.course_name, c.course_description 
        FROM courses c 
        JOIN student_courses sc ON c.course_id = sc.course_id 
        WHERE sc.student_id = ? 
        """;

    private final static String FIND_SQL = "SELECT * FROM courses";
    private final static String SAVE_SQL = "INSERT INTO courses(course_name, course_description) VALUES (?, ?)";

    private final JdbcTemplate jdbcTemplate;
    private final CourseRowMapper courseRowMapper;

    public JdbcCourseDao(JdbcTemplate jdbcTemplate, CourseRowMapper courseRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.courseRowMapper = courseRowMapper;
    }

    @Override
    public List<Course> findAll() {
        try {
            return jdbcTemplate.query(FIND_SQL, courseRowMapper);
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public void save(Course course) {
        try {
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(con -> {
                PreparedStatement preparedStatement = con.prepareStatement(SAVE_SQL, new String[]{"course_id"});
                preparedStatement.setString(1, course.getName());
                preparedStatement.setString(2, course.getDescription());
                return preparedStatement;
            }, keyHolder);

            course.setId(keyHolder.getKey().intValue());
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Course> findByStudentId(int studentId) {
        try {
            return jdbcTemplate.query(FIND_COURSES_BY_STUDENT_ID_SQL, courseRowMapper, studentId);
        } catch (DataAccessException e) {
            throw new DaoException(e.getMessage());
        }
    }
}