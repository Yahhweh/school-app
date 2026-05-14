package kegly.organisation.schoolconsoleapp.service.mapper;

import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.service.dto.request.GroupRequestDto;
import kegly.organisation.schoolconsoleapp.service.dto.response.GroupResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    GroupResponseDto toDto(Group group);

    List<GroupResponseDto> allToDto(List<Group> groups);

    Group toEntity(GroupRequestDto dto);

    Group updateEntity(@MappingTarget Group group, GroupRequestDto dto);
}