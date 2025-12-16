package kegly.organisation.schoolconsoleapp.service.implementation;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {
    GroupDao groupDao;

    public GroupServiceImpl(GroupDao groupDao) {
        this.groupDao = groupDao;
    }

    @Override
    public List<Group> findAllGroups() {
        return groupDao.findAll();
    }

    @Override
    public void addGroup(Group group) {
        groupDao.save(group);
    }

    @Override
    public List<Group> findGroupsWithLessOrEqualStudents(int count) {
        return groupDao.findWithLessOrEqualStudents(count);
    }

}
