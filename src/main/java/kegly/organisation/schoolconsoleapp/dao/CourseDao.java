package kegly.organisation.schoolconsoleapp.dao;

import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseDao extends JpaRepository<Course, Long> {
    List<Course> findAll();

    Course save(Course course);

    @Query("SELECT s.courses FROM Student s WHERE s.id = :studentId")
    List<Course> findByStudentId(@Param("studentId") int studentId);

    @Query("Select c FROM Course c WHERE c.name = :courseName")
    Optional<Course> findByName(@Param("courseName") String courseName);

    Optional<Course> findById(int courseId);
}
