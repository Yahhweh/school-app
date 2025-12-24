package kegly.organisation.schoolconsoleapp.dao.jdbc;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JPACourseDao implements CourseDao {

    private static final String FIND_COURSES_BY_STUDENT_ID_SQL = """
         SELECT c FROM Student s\s
         JOIN  s.studentCourse c\s
         WHERE s.id = : studentId\s
        \s""";

    private final static String FIND_SQL = "SELECT c FROM Course c ";
    private final static String FIND_BY_NAME_SQL = "SELECT c FROM Course c WHERE c.name = :courseName";

    @PersistenceContext
    private final EntityManager entityManager;

    public JPACourseDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Course> findAll() {
        try {
            return entityManager.createQuery(FIND_SQL, Course.class)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find all courses ", e);
        }
    }

    @Override
    @Transactional
    public void save(Course course) {
        try {
            entityManager.persist(course);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to save course: " + course.getName(), e);
        }
    }

    @Override
    public List<Course> findByStudentId(int studentId) {
        try {
            return entityManager.createQuery(FIND_COURSES_BY_STUDENT_ID_SQL, Course.class)
                .setParameter("studentId", studentId)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find courses with student id: " + studentId, e);
        }
    }

    @Override
    public Optional<Course> findByName(String courseName) {
        try {
            Course course = entityManager.createQuery(FIND_BY_NAME_SQL, Course.class)
                .setParameter("courseName", courseName)
                .getSingleResult();
            return Optional.ofNullable(course);
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DaoException("Failed to find course by name:" + courseName, e);
        }
    }
}