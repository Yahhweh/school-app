package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {

    private final GroupDao groupDao;

    public GroupService(GroupDao groupDao) {
        this.groupDao = groupDao;
    }

    public List<Group> findAllGroups() {
        return groupDao.findAll();
    }

    public void createGroup(Group group) {
        groupDao.save(group);
    }

    public List<Group> findGroupsWithLessOrEqualStudents(int count) {
        return groupDao.findWithLessOrEqualStudents(count);
    }

}
