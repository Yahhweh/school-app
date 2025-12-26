package kegly.organisation.schoolconsoleapp.dao.jpa;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.dao.CourseDao;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JPACourseDao implements CourseDao {

    @PersistenceContext
    private final EntityManager entityManager;

    public JPACourseDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Course> findAll() {
        try {
            return entityManager.createNamedQuery("JPACourseDao.findAll", Course.class)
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
            return entityManager.createNamedQuery("JPACourseDao.findByStudentId", Course.class)
                .setParameter("studentId", studentId)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find courses with student id: " + studentId, e);
        }
    }

    @Override
    public Optional<Course> findByName(String courseName) {
        try {
            Course course = entityManager.createNamedQuery("JPACourseDao.findByName", Course.class)
                .setParameter("courseName", courseName)
                .getSingleResult();
            return Optional.ofNullable(course);
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DaoException("Failed to find course by name:" + courseName, e);
        }
    }

    @Override
    public Optional<Course> findById(int courseId) {
        try {
            return Optional.ofNullable(entityManager.find(Course.class, courseId));
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find course by id:" + courseId, e);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }
}