package com.arabicaman.jdbcpgtutorial.department.mapper;

import com.arabicaman.jdbcpgtutorial.core.utility.Jsons;
import com.arabicaman.jdbcpgtutorial.department.Department;
import java.time.OffsetDateTime;
import java.util.Map;
import lombok.experimental.UtilityClass;
import org.springframework.jdbc.core.RowMapper;

@UtilityClass
public class DepartmentRowMapper {
    public final RowMapper<Department> instance =
            (rs, _) -> {
                var metadata = Jsons.toMap(rs.getString("metadata"));
                return new Department(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("code"),
                        metadata,
                        rs.getObject("created_ts", OffsetDateTime.class),
                        rs.getObject("last_modified_ts", OffsetDateTime.class));
            };

    public RowMapper<Department> withPrefix(String prefix) {
        return (rs, _) ->
                new Department(
                        rs.getLong(prefix + "id"),
                        rs.getString(prefix + "name"),
                        rs.getString(prefix + "code"),
                        Map.of(),
                        null,
                        null);
    }
}
