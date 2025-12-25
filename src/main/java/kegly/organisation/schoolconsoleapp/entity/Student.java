package kegly.organisation.schoolconsoleapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@Entity
@Table(name = "students")
@NamedQueries({
    @NamedQuery(name = "JPAStudentDao.findAll", query = "FROM Student s"),
    @NamedQuery(name = "JPAStudentDao.findById", query = "SELECT s FROM Student s WHERE s.id =: studentId"),
    @NamedQuery(name = "JPAStudentDao.findByCourseName", query = """
         SELECT s
         FROM Student s
         JOIN s.studentCourse c
         WHERE c.name = :name
        """)
})
public class Student implements Serializable {

    @Id
    @SequenceGenerator(name = "student_seq",
        sequenceName = "students_student_id_seq", allocationSize = 200)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq")
    @Column(name = "student_id")
    private Integer id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private Group group;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "student_courses",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id"))
    private Set<Course> studentCourse = new HashSet<>();

    public Student(Group group, String firstName, String lastName) {
        this.group = group;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Student(Integer studentId, Group group, String firstName, String lastName) {
        this.id = studentId;
        this.group = group;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Student() {

    }
}