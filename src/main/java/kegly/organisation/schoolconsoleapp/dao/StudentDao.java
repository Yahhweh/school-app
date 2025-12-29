package kegly.organisation.schoolconsoleapp.dao;

import jakarta.transaction.Transactional;
import kegly.organisation.schoolconsoleapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentDao extends JpaRepository<Student, Long> {
    Student save(Student student);

    List<Student> findAll();

    void delete(Student student);

    @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.name = :name")
    List<Student> findByCourseName(@Param("name") String courseName);

    @Modifying
    @Query("UPDATE Student s SET s.firstName = :#{#student?.firstName}, " +
        "s.lastName = :#{#student?.lastName}, " +
        "s.group = :#{#student?.group} " +
        "WHERE s.id = :#{#student?.id}")
    void update(@Param("student") Student student);

    Optional<Student> findById(int studentId);
}
