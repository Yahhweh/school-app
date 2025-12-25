package kegly.organisation.schoolconsoleapp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Data
@Entity
@Table(name = "groups")
@NamedQueries({@NamedQuery(name = "JPAGroupDao.findAll", query = "FROM Group g"),
    @NamedQuery(name = "JPAGroupDao.findWithLessOrEqualStudents", query = """
        SELECT g
        FROM Group g
        LEFT JOIN Student s ON g.id = s.group.id 
        GROUP BY g
        HAVING COUNT(s) <= :count
        """),

})
public class Group implements Serializable {

    @Id
    @SequenceGenerator(name = "group_seq",
        sequenceName = "groups_group_id_seq", allocationSize = 10)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "group_seq")
    @Column(name = "group_id")
    private Integer id;
    @Column(name = "group_name")
    private String name;

    public Group(String name) {
        this.name = name;
    }

    public Group(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Group() {

    }
}