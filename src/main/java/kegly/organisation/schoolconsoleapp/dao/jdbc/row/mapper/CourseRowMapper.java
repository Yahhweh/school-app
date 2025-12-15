package kegly.organisation.schoolconsoleapp.dao.jdbc.row.mapper;

import kegly.organisation.schoolconsoleapp.entity.Course;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class CourseRowMapper implements RowMapper<Course> {

    @Override
    public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
        Integer courseId = rs.getObject("course_id", Integer.class);
        String courseName = rs.getString("course_name");
        String courseDescription = rs.getString("course_description");
        
        return new Course(courseId, courseName, courseDescription);
    }
}
