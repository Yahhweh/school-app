package kegly.organisation.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.dao.DaoException;
import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JPAGroupDao implements GroupDao {

    @PersistenceContext
    private final EntityManager entityManager;

    public JPAGroupDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Group> findAll() {
        try {
            return entityManager
                .createNamedQuery("JPAGroupDao.findAll", Group.class)
                .getResultList();

        } catch (DataAccessException e) {
            throw new DaoException("Failed to find all groups", e);
        }
    }

    @Override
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
            return entityManager.createNamedQuery(
                    "JPAGroupDao.findWithLessOrEqualStudents", Group.class)
                .setParameter("count", count)
                .getResultList();
        } catch (DataAccessException e) {
            throw new DaoException("Failed to find groups with <= count: " + count + " students", e);
        }
    }
}