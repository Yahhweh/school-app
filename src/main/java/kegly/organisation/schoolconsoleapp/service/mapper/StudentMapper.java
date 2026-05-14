package kegly.organisation.schoolconsoleapp.service.mapper;

import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.entity.Student;
import kegly.organisation.schoolconsoleapp.repository.CourseRepository;
import kegly.organisation.schoolconsoleapp.repository.StudentRepository;
import kegly.organisation.schoolconsoleapp.service.dto.request.StudentRequestDto;
import kegly.organisation.schoolconsoleapp.service.dto.response.StudentResponseDto;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Component;

import javax.annotation.processing.Generated;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedSourcePolicy = ReportingPolicy.IGNORE,
    componentModel = "spring")
@NoArgsConstructor
@AllArgsConstructor
public abstract class StudentMapper {

    private CourseRepository courseRepository;

    @Mapping(target = "group.id", source = "groupId")
    @Mapping
        (target = "courses", source = "courseIds")
    abstract Student toEntity(StudentRequestDto studentRequestDto);

    @Mapping(source = "group.id", target = "groupId")
    @Mapping(source = "courses", target = "courseIds")
    public abstract StudentResponseDto toDto(Student student);

    public abstract List<StudentResponseDto> allToDto(List<Student> students);
    public abstract List<StudentResponseDto> allToDto(Page<Student> students);

    Set<Long> coursesToIds(Set<Course> courses) {
        Set<Long> ids = new HashSet<>();
        for (Course course : courses) {
            if (course == null) {
                continue;
            }
            ids.add(course.getId());
        }
        return ids;
    }

    Set<Course> idsToStudents(Set<Long> ids) {
        return new HashSet<>(courseRepository.findAllById(ids));
    }
}



