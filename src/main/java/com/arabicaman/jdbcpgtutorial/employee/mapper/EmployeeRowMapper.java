package com.arabicaman.jdbcpgtutorial.employee.mapper;

import com.arabicaman.jdbcpgtutorial.core.utility.Jsons;
import com.arabicaman.jdbcpgtutorial.employee.Employee;
import com.arabicaman.jdbcpgtutorial.employee.EmployeeStatus;
import com.arabicaman.jdbcpgtutorial.employee.projection.EmployeeSummary;
import com.arabicaman.jdbcpgtutorial.employee.projection.EmployeeWithDepartment;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import org.springframework.jdbc.core.RowMapper;

@UtilityClass
public class EmployeeRowMapper {
    public final RowMapper<Employee> instance =
            (rs, _) ->
                    new Employee(
                            rs.getLong("id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("email"),
                            rs.getBigDecimal("salary"),
                            rs.getDate("hire_date") != null
                                    ? rs.getDate("hire_date").toLocalDate()
                                    : null,
                            rs.getObject("department_id", Long.class),
                            EmployeeStatus.fromString(rs.getString("status")));

    public final RowMapper<Employee> full =
            (rs, _) -> {
                var tagsArr = rs.getArray("tags");
                List<String> tags =
                        tagsArr != null ? List.of((String[]) tagsArr.getArray()) : List.of();
                var profile = Jsons.toMap(rs.getString("profile"));
                var uuidStr = rs.getString("uuid");
                var uuid = uuidStr != null ? UUID.fromString(uuidStr) : null;
                return new Employee(
                        rs.getLong("id"),
                        uuid,
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getBigDecimal("salary"),
                        rs.getDate("hire_date") != null
                                ? rs.getDate("hire_date").toLocalDate()
                                : null,
                        rs.getObject("department_id", Long.class),
                        EmployeeStatus.fromString(rs.getString("status")),
                        tags,
                        profile,
                        rs.getObject("created_ts", OffsetDateTime.class),
                        rs.getObject("last_modified_ts", OffsetDateTime.class),
                        null,
                        List.of());
            };

    public final RowMapper<Employee> withPrefix(String prefix) {
        return (rs, _) ->
                new Employee(
                        rs.getLong(prefix + "id"),
                        rs.getString(prefix + "first_name"),
                        rs.getString(prefix + "last_name"),
                        rs.getString(prefix + "email"),
                        rs.getBigDecimal(prefix + "salary"),
                        rs.getDate(prefix + "hire_date") != null
                                ? rs.getDate(prefix + "hire_date").toLocalDate()
                                : null,
                        rs.getObject(prefix + "department_id", Long.class),
                        EmployeeStatus.fromString(rs.getString(prefix + "status")));
    }

    public final RowMapper<EmployeeSummary> summary =
            (rs, _) ->
                    new EmployeeSummary(
                            rs.getLong("id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("email"));

    public final RowMapper<EmployeeWithDepartment> withDepartment =
            (rs, _) ->
                    new EmployeeWithDepartment(
                            rs.getLong("id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("email"),
                            rs.getString("department_name"),
                            rs.getString("department_code"));
}
