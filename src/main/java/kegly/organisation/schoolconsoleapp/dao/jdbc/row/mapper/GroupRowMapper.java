package kegly.organisation.schoolconsoleapp.dao.jdbc.row.mapper;

import kegly.organisation.schoolconsoleapp.entity.Group;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class GroupRowMapper implements RowMapper<Group> {

    @Override
    public Group mapRow(ResultSet rs, int rowNum) throws SQLException {
        Integer groupId = rs.getObject("group_id", Integer.class);
        String groupName = rs.getString("group_name");

        return new Group(groupId, groupName);
    }
}
