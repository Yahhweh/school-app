package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.entity.Group;
import kegly.organisation.schoolconsoleapp.entity.Student;
import kegly.organisation.schoolconsoleapp.service.GroupService;
import kegly.organisation.schoolconsoleapp.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentsGeneratorTest {

    @Mock
    StudentService studentService;
    @Mock
    GroupService groupService;
    @InjectMocks
    StudentsGenerator studentsGenerator;
    private static final int studentsAmount = 200;

    @Test
    public void generate_shouldSaveStudents() {
        studentsGenerator.generate(studentsAmount);
        verify(studentService, times(200)).createStudent(any(Student.class));
    }

    @Test
    public void generate_shouldSaveNothing() {
        studentsGenerator.generate(0);
        verify(studentService, times(0)).createStudent(any(Student.class));
    }

    @Test
    void assignRandomGroups_shouldDoNothing_whenNoGroups() {
        when(groupService.findAllGroups()).thenReturn(Collections.emptyList());
        when(studentService.findAllStudents()).thenReturn(new ArrayList<>(createStudents(10)));

        studentsGenerator.assignRandomGroups(1, 10);

        verify(studentService, never()).renameStudent(any());
    }

    @Test
    void assignRandomGroups_shouldDoNothing_whenNoStudents() {
        when(groupService.findAllGroups()).thenReturn(createGroups(5));
        when(studentService.findAllStudents()).thenReturn(new ArrayList<>());

        studentsGenerator.assignRandomGroups(1, 10);

        verify(studentService, never()).renameStudent(any());
    }


    private List<Student> createStudents(int count) {
        return LongStream.rangeClosed(1, count)
            .mapToObj(i -> new Student(i, null, "Student" + 1, "LastStudent" + 1))
            .collect(Collectors.toList());
    }

    private List<Group> createGroups(int count) {
        return LongStream.rangeClosed(1, count)
            .mapToObj(i -> new Group("Group" + 1))
            .collect(Collectors.toList());
    }
}