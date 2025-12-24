package kegly.organisation.schoolconsoleapp.dao.jdbc;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JPAGroupDao implements GroupDao {

    private static final String FIND_ALL_SQL = "SELECT c FROM Group c";

    private static final String FIND_WITH_LESS_OR_EQUAL_STUDENTS_SQL = """
        SELECT g
        FROM Group g
        LEFT JOIN Student s ON g.id = s.groupId 
        GROUP BY g
        HAVING COUNT(s) <= :count
        """;

    private final EntityManager entityManager;

    public JPAGroupDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Group> findAll() {
        try {
            return entityManager
                .createQuery(FIND_ALL_SQL, Group.class)
                .getResultList();

        } catch (DataAccessException e) {
            throw new DaoException("Failed to find all groups", e);
        }
    }

    @Override
    @Transactional
    public void save(Group group) {
        try {
            entityManager.merge(group);
        } catch (DataAccessException e) {
            throw new DaoException("Failed to save group: " + group.getName(), e);
        }
    }

    @Override
    public List<Group> findWithLessOrEqualStudents(int count) {
        try {
            return entityManager.createQuery(
                    FIND_WITH_LESS_OR_EQUAL_STUDENTS_SQL, Group.class)
                .setParameter("count", count)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find groups with <= count: " + count + " students", e);
        }
    }
}