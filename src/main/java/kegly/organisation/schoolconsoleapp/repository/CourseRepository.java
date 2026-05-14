package kegly.organisation.schoolconsoleapp.repository;

import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("SELECT s.courses FROM Student s WHERE s.id = :studentId")
    List<Course> findByStudentId(@Param("studentId") int studentId);

    Optional<Course> findByName(String name);
}
