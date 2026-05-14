package kegly.organisation.schoolconsoleapp.repository;

import kegly.organisation.schoolconsoleapp.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

    @Query("FROM Group g LEFT JOIN Student s ON g.id = s.group.id GROUP BY g HAVING COUNT(s) <= :count")
    List<Group> findWithLessOrEqualStudents(@Param("count") int count);
}
