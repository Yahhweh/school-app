package kegly.organisation.schoolconsoleapp.dao.jdbc;

import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.dao.jdbc.rowmapper.StudentRowMapper;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Types;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcStudentDao implements StudentDao {

    private static final String SAVE_SQL = "INSERT INTO students (group_id, first_name, last_name) VALUES (?, ?, ?)";
    private static final String FIND_ALL_SQL = "SELECT * FROM students";
    private static final String UPDATE_SQL = "UPDATE students SET group_id = ?, first_name = ?, last_name = ? WHERE student_id = ?";
    private static final String DELETE_BY_ID_SQL = "DELETE FROM students WHERE student_id = ?";
    private static final String FIND_BY_ID_SQL = "SELECT * FROM students WHERE student_id =?";

    private static final String REMOVE_FROM_COURSE_SQL = "DELETE FROM student_courses WHERE student_id = ? AND course_id = ?";
    private static final String ADD_COURSE_TO_STUDENT_SQL = "INSERT INTO student_courses(student_id, course_id) VALUES(?, ?) ON CONFLICT(student_id, course_id) DO NOTHING";

    private static final String FIND_BY_COURSE_NAME_SQL = """
        SELECT s.student_id, s.group_id, s.first_name, s.last_name
        FROM students s
        JOIN student_courses sc ON s.student_id = sc.student_id
        JOIN courses c ON sc.course_id = c.course_id
        WHERE c.course_name = ?
        """;

    private final JdbcTemplate jdbcTemplate;
    private final StudentRowMapper studentRowMapper;

    public JdbcStudentDao(JdbcTemplate jdbcTemplate, StudentRowMapper studentRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.studentRowMapper = studentRowMapper;
    }

    @Override
    public void update(Student student) {
        try {
            jdbcTemplate.update(UPDATE_SQL, student.getGroupId(), student.getFirstName(), student.getLastName(), student.getId());
        } catch (DataAccessException e) {
            throw new DaoException("Failed to update student: " + student.getFirstName() + " " + student.getLastName(), e);
        }
    }

    @Override
    public Optional<Student> findById(int studentId) {
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(FIND_BY_ID_SQL, studentRowMapper, studentId));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find student by id:" + studentId, e);
        }
    }

    @Override
    public void save(Student student) {
        try {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(SAVE_SQL, new String[]{("student_id")});
                ps.setObject(1, student.getGroupId(), Types.INTEGER);
                ps.setString(2, student.getFirstName());
                ps.setString(3, student.getLastName());
                return ps;
            }, keyHolder);
            if (keyHolder.getKey() != null) {
                student.setId(keyHolder.getKey().intValue());
            }
        } catch (DataAccessException e) {
            throw new DaoException("Failed to save student: "
                + student.getFirstName() + " " + student.getLastName(), e);
        }
    }

    @Override
    public List<Student> findAll() {
        try {
            return jdbcTemplate.query(FIND_ALL_SQL, studentRowMapper);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find all students ", e);
        }
    }

    @Override
    public void addCourseToStudent(int studentId, int courseId) {
        try {
            jdbcTemplate.update(ADD_COURSE_TO_STUDENT_SQL, studentId, courseId);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to add course to student, student id: " + studentId
                + " course id: " + courseId, e);
        }
    }

    public void deleteById(int studentId) {
        try {
            jdbcTemplate.update(DELETE_BY_ID_SQL, studentId);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to delete student with id: " + studentId, e);
        }
    }

    @Override
    public void removeFromCourse(int studentId, int courseId) {

        try {
            jdbcTemplate.update(REMOVE_FROM_COURSE_SQL, studentId, courseId);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to remove student from course, student id: " +
                studentId + "course id: " + courseId, e);
        }
    }

    @Override
    public List<Student> findByCourseName(String courseName) {
        try {
            return jdbcTemplate.query(FIND_BY_COURSE_NAME_SQL, studentRowMapper, courseName);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find students by course with name: " + courseName, e);
        }
    }
}