package kegly.organisation.schoolconsoleapp.service;

import jakarta.persistence.EntityNotFoundException;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.repository.GroupRepository;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.service.dto.request.CourseRequestDto;
import kegly.organisation.schoolconsoleapp.service.dto.request.GroupRequestDto;
import kegly.organisation.schoolconsoleapp.service.mapper.GroupMapper;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Log4j2
@Transactional(readOnly = true)
@AllArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    public List<Group> findAllGroups() {
        List<Group> groups = groupRepository.findAll();
        log.debug("Found {} groups in db", groups.size());
        return groups;
    }

    @Transactional
    public Group createGroup(Group group) {
        groupRepository.save(group);
        log.info("Group saved successfully. Name: {}", group.getName());

        return group;
    }

    @Transactional
    public Group createGroup(GroupRequestDto dto) {
        Group group = groupMapper.toEntity(dto);
        groupRepository.save(group);
        log.info("Group saved successfully. Name: {}", group.getName());
        return group;
    }

    public List<Group> findGroupsWithLessOrEqualStudents(int count) {
        List<Group> groups = groupRepository.findWithLessOrEqualStudents(count);
        log.debug("Found {} groups in db with student count <= {}", groups.size(), count);
        return groups;
    }

    public Group findGroup(Long groupId) {
        return groupRepository.findById(groupId)
            .orElseThrow(() -> new EntityNotFoundException("Group not found, id: " + groupId));
    }

    @Transactional
    public void remove(Long groupId) {
        Group group = groupRepository.findById(groupId)
            .orElseThrow(() -> new EntityNotFoundException("Group not found, id: " + groupId));

        groupRepository.delete(group);
    }

    @Transactional
    public Group update(Long id, GroupRequestDto dto) {
        Group group = groupRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Group not found: " + id));
        return groupMapper.updateEntity(group, dto);
    }
}