package kegly.organisation.schoolconsoleapp.service.datagenerator;

import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseGenerator implements DataGenerator {

    private static final List<String> subjects = List.of(
        "Mathematics",
        "Physics",
        "Chemistry",
        "Biology",
        "Geography",
        "History",
        "Information Technologies",
        "Literature",
        "English Language",
        "Computer Graphics"
    );

    private final CourseService courseService;

    public CourseGenerator(CourseService courseService) {
        this.courseService = courseService;
    }

    @Override
    public void generate(int amount) {
        for (int i = 0; i < amount; i++) {
            courseService.createCourse(new Course(subjects.get(i), generateDescription(subjects.get(i))));
        }
    }

    private String generateDescription(String subject) {
        return "It is " + subject + ". You will study this subject the whole year";
    }
}
