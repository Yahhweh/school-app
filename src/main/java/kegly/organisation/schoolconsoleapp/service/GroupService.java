package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.dao.GroupDao;
import kegly.organisation.schoolconsoleapp.entity.Group;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Log4j2
@Transactional(readOnly = true)
public class GroupService {

    private final GroupDao groupDao;

    public GroupService(GroupDao groupDao) {
        this.groupDao = groupDao;
    }

    public List<Group> findAllGroups() {
        List<Group> groups = groupDao.findAll();
        log.debug("Found {} groups in db", groups.size());
        return groups;
    }

    @Transactional
    public void createGroup(Group group) {
        groupDao.save(group);
        log.info("Group saved successfully. Name: {}", group.getName());
    }

    public List<Group> findGroupsWithLessOrEqualStudents(int count) {
        List<Group> groups = groupDao.findWithLessOrEqualStudents(count);
        log.debug("Found {} groups in db with student count <= {}", groups.size(), count);
        return groups;
    }

}