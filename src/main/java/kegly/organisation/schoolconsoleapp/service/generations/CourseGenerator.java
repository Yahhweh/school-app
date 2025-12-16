package kegly.organisation.schoolconsoleapp.service.generations;

import kegly.organisation.schoolconsoleapp.entity.Course;
import kegly.organisation.schoolconsoleapp.service.implementation.CourseServiceImpl;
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

    private final CourseServiceImpl courseServiceImpl;

    public CourseGenerator(CourseServiceImpl courseServiceImpl) {
        this.courseServiceImpl = courseServiceImpl;
    }

    @Override
    public void generate(int amount) {
        for (int i = 0; i < amount; i++) {
            courseServiceImpl.addCourse(new Course(subjects.get(i), generateDescription(subjects.get(i))));
        }
    }

    private String generateDescription(String subject) {
        return "It is " + subject + ". You will study this subject the whole year";
    }
}
