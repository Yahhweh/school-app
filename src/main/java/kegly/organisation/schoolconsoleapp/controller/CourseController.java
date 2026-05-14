package kegly.organisation.schoolconsoleapp.controller;

import jakarta.validation.Valid;
import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.service.CourseService;
import kegly.organisation.schoolconsoleapp.service.dto.request.CourseRequestDto;
import kegly.organisation.schoolconsoleapp.service.dto.response.CourseResponseDto;
import kegly.organisation.schoolconsoleapp.service.mapper.CourseMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/courses")
@AllArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final CourseMapper courseMapper;

    @GetMapping()
    public ResponseEntity<List<CourseResponseDto>> getCourses() {
        List<Course> courses = courseService.findAllCourses();

        return ResponseEntity
            .ok(courseMapper.allToDto(courses));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDto> getCourse(@PathVariable Long id) {
        Course course = courseService.findCourse(id);

        return ResponseEntity
            .ok(courseMapper.toDto(course));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.remove(id);
        log.debug("Deleted course with id {}", id);
        return ResponseEntity
            .noContent()
            .build();

    }

    @PostMapping
    public ResponseEntity<CourseResponseDto> createCourse(@RequestBody @Valid CourseRequestDto dto) {
        Course created = courseService.createCourse(dto);
        CourseResponseDto response = courseMapper.toDto(created);

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(created.getId())
            .toUri();

        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDto> updateCourse(
        @PathVariable Long id,
        @RequestBody @Valid CourseRequestDto dto) {
        Course updated = courseService.update(id, dto);
        return ResponseEntity.ok(courseMapper.toDto(updated));
    }
}
