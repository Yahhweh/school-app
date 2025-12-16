package kegly.organisation.schoolconsoleapp.service;

import kegly.organisation.schoolconsoleapp.entity.Group;

import java.util.List;

public interface GroupService {

    List<Group> findAllGroups();

    void addGroup(Group group);

    List<Group> findGroupsWithLessOrEqualStudents(int count);
}
