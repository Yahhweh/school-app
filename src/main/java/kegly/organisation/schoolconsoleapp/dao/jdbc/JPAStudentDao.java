package kegly.organisation.schoolconsoleapp.dao.jdbc;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.StudentDao;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JPAStudentDao implements StudentDao {

    private static final String FIND_ALL_SQL = "SELECT s FROM Student s";
    private static final String FIND_BY_ID_SQL = "SELECT s FROM Student s WHERE s.id =: studentId";

        private static final String FIND_BY_COURSE_NAME_SQL = """
            SELECT s\s
            FROM Student s\s
            JOIN s.studentCourse c\s
            WHERE c.name = :name
           \s""";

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
            return Optional.ofNullable(entityManager.createQuery(FIND_BY_ID_SQL, Student.class)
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
            return entityManager.createQuery(FIND_ALL_SQL, Student.class)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find all students ", e);
        }
    }

    @Override
    @Transactional
    public void addCourseToStudent(int studentId, int courseId) {
        try {
            Course course = entityManager.find(Course.class, courseId);
            Student student = entityManager.find(Student.class, studentId);

            if(course!= null && student != null) student.getStudentCourse().add(course);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to add course to student, student id: " + studentId
                + " course id: " + courseId, e);
        }
    }

    @Override
    @Transactional
    public void deleteById(int studentId) {
        try {
            Student student = entityManager.find(Student.class, studentId);

            if (student != null) {
                entityManager.remove(student);
            }
        } catch (DataAccessException e) {
            throw new DaoException("Failed to delete student with id: " + studentId, e);
        }
    }

    @Override
    @Transactional
    public void removeFromCourse(int studentId, int courseId) {
        try {
            Course course = entityManager.find(Course.class, courseId);
            Student student = entityManager.find(Student.class, studentId);

            if(course!= null && student != null) student.getStudentCourse().remove(course);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to remove student from course, student id: " +
                studentId + "course id: " + courseId, e);
        }
    }

    @Override
    public List<Student> findByCourseName(String courseName) {
        try {
            return entityManager.createQuery(FIND_BY_COURSE_NAME_SQL, Student.class)
                .setParameter("name", courseName)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find students by course with name: " + courseName, e);
        }
    }
}