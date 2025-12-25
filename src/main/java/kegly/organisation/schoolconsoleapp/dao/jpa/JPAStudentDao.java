package kegly.organisation.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JPAStudentDao implements StudentDao {

    private final EntityManager entityManager;

    public JPAStudentDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void update(Student student) {
        try {
            entityManager.merge(student);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to update student: " + student.getFirstName() + " " + student.getLastName(), e);
        }
    }

    @Override
    public Optional<Student> findById(int studentId) {
        try {
            return Optional.ofNullable(entityManager.createNamedQuery("JPAStudentDao.findById", Student.class)
                .setParameter("studentId", studentId)
                .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find student by id:" + studentId, e);
        }
    }

    @Override
    @Transactional
    public void save(Student student) {
        try {
            entityManager.persist(student);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to save student: "
                + student.getFirstName() + " " + student.getLastName(), e);
        }
    }

    @Override
    public List<Student> findAll() {
        try {
            return entityManager.createNamedQuery("JPAStudentDao.findAll", Student.class)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find all students ", e);
        }
    }

    @Override
    public Student findStudentById(int studentId) {
        try {
            return entityManager.find(Student.class, studentId);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find student by id:" + studentId, e);
        }
    }

    @Override
    public Course findCourseById(int courseId) {
        try {
            return entityManager.find(Course.class, courseId);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find course by id:" + courseId, e);
        }
    }

    @Override
    public void delete(Student student) {
        try {
            entityManager.remove(entityManager.contains(student) ? student : entityManager.merge(student));
        } catch (DataAccessException e) {
            throw new DaoException("Technical error during deletion of student: " + student.getId(), e);
        }
    }

    @Override
    public List<Student> findByCourseName(String courseName) {
        try {
            return entityManager.createNamedQuery("JPAStudentDao.findByCourseName", Student.class)
                .setParameter("name", courseName)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find students by course with name: " + courseName, e);
        }
    }
}