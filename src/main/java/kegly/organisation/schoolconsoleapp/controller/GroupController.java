package kegly.organisation.schoolconsoleapp.controller;

import jakarta.validation.Valid;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import kegly.organisation.schoolconsoleapp.service.dto.request.GroupRequestDto;
import kegly.organisation.schoolconsoleapp.service.dto.response.GroupResponseDto;
import kegly.organisation.schoolconsoleapp.service.mapper.GroupMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/groups")
@AllArgsConstructor
public class GroupController {

    private final GroupService groupService;
    private final GroupMapper groupMapper;

    @GetMapping
    public ResponseEntity<List<GroupResponseDto>> getGroups() {
        List<Group> groups = groupService.findAllGroups();

        return ResponseEntity
            .ok(groupMapper.allToDto(groups));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupResponseDto> getGroup(@PathVariable Long id) {
        Group group = groupService.findGroup(id);

        return ResponseEntity
            .ok(groupMapper.toDto(group));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroup(@PathVariable Long id) {
        groupService.remove(id);
        log.debug("Deleted group with id {}", id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<GroupResponseDto> createGroup(@RequestBody @Valid GroupRequestDto dto) {
        Group created = groupService.createGroup(dto);
        GroupResponseDto response = groupMapper.toDto(created);

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(created.getId())
            .toUri();

        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupResponseDto> update(
        @PathVariable Long id,
        @RequestBody @Valid GroupRequestDto dto) {
        Group updated = groupService.update(id, dto);
        return ResponseEntity.ok(groupMapper.toDto(updated));
    }
}