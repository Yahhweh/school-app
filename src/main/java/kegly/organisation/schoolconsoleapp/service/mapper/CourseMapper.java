package kegly.organisation.schoolconsoleapp.service.mapper;

import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.service.dto.request.CourseRequestDto;
import kegly.organisation.schoolconsoleapp.service.dto.response.CourseResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy =  NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface CourseMapper {

    Course toEntity(CourseRequestDto courseRequestDto);

    CourseResponseDto toDto(Course course);
    List<CourseResponseDto> allToDto(List<Course> courses);

    Course updateEntityFromDto(@MappingTarget Course course, CourseRequestDto courseRequestDto);
}
