package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.jdbc.rowmapper.CourseRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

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
    private final static String FIND_BY_NAME_SQL = "SELECT * FROM courses WHERE course_name = ?";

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
            throw new DaoException("Failed to find all courses ", e);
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

            if (keyHolder.getKey() != null) {
                course.setId(keyHolder.getKey().intValue());
            }
        } catch (DataAccessException e) {
            throw new DaoException("Failed to save course: " + course.getName(), e);
        }
    }

    @Override
    public List<Course> findByStudentId(int studentId) {
        try {
            return jdbcTemplate.query(FIND_COURSES_BY_STUDENT_ID_SQL, courseRowMapper, studentId);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find courses with student id: " + studentId, e);
        }
    }

    @Override
    public Optional<Course> findByName(String courseName) {
        try {
            Course course = jdbcTemplate.queryForObject(FIND_BY_NAME_SQL, courseRowMapper, courseName);
            return Optional.ofNullable(course);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find course by name:" + courseName, e);
        }
    }
}