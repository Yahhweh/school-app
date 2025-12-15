package kegly.organisation.schoolconsoleapp.dao.jdbc.row.mapper;

import kegly.organisation.schoolconsoleapp.entity.Student;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class StudentRowMapper implements RowMapper<Student> {

    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Integer studentId = rs.getObject("student_id", Integer.class);
        Integer groupId = rs.getObject("group_id", Integer.class);
        String firstName = rs.getString("first_name");
        String lastName = rs.getString("last_name");
        
        return new Student(studentId, groupId, firstName, lastName);
    }
}
