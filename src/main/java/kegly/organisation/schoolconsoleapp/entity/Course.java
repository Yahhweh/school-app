package kegly.organisation.schoolconsoleapp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Data
@Entity
@Table(name = "courses")
@NamedQueries({@NamedQuery(name = "JPACourseDao.findAll", query = "SELECT c FROM Course c"),
    @NamedQuery(name = "JPACourseDao.findByStudentId", query = "SELECT c FROM Student s " +
        "JOIN  s.studentCourse c " +
        "WHERE s.id = : studentId"),
    @NamedQuery(name = "JPACourseDao.findByName", query = "SELECT c FROM Course c WHERE c.name = :courseName")})
public class Course implements Serializable {

    @Id
    @SequenceGenerator(name = "course_seq",
        sequenceName = "courses_course_id_seq", allocationSize = 10)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "course_seq")
    @Column(name = "course_id")
    private Integer id;
    @Column(name = "course_name")
    private String name;
    @Column(name = "course_description")
    private String description;

    public Course(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Course(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Course() {
    }
}
