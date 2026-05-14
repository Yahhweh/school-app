package kegly.organisation.schoolconsoleapp.controller;

import kegly.organisation.schoolconsoleapp.entity.Student;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import kegly.organisation.schoolconsoleapp.service.dto.response.StudentResponseDto;
import kegly.organisation.schoolconsoleapp.service.mapper.StudentMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
@AllArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    @GetMapping()
    public ResponseEntity<List<StudentResponseDto>> getStudents(@PageableDefault(sort = "id", direction = Sort.Direction.ASC)
                                                                Pageable pageable){
        Page<Student> students = studentService.findAll(pageable);

        return ResponseEntity
            .ok(studentMapper.allToDto(students));
    }


}
