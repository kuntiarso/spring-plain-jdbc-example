package com.arabicaman.jdbcpgtutorial.department.mapper;

import com.arabicaman.jdbcpgtutorial.core.helper.AbstractMapper;
import com.arabicaman.jdbcpgtutorial.department.Department;
import com.arabicaman.jdbcpgtutorial.employee.Employee;
import com.arabicaman.jdbcpgtutorial.employee.EmployeeStatus;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

@Slf4j
public class DepartmentWithEmployeesExtractor extends AbstractMapper
        implements ResultSetExtractor<Map<Department, List<Employee>>> {
    @Override
    public Map<Department, List<Employee>> extractData(ResultSet rs)
            throws SQLException, DataAccessException {
        SequencedMap<Long, Department> departmentMap = new LinkedHashMap<>();
        SequencedMap<Long, List<Employee>> employeesMap = new LinkedHashMap<>();
        while (rs.next()) {
            var departmentId = rs.getLong("department_id");
            addDepartmentIfEmpty(rs, departmentMap, departmentId);
            var employeeId = rs.getObject("employee_id", Long.class);
            if (employeeId != null) {
                var employee =
                        new Employee(
                                employeeId,
                                rs.getString("first_name"),
                                rs.getString("last_name"),
                                rs.getString("email"),
                                rs.getBigDecimal("salary"),
                                rs.getDate("hire_date") != null
                                        ? rs.getDate("hire_date").toLocalDate()
                                        : null,
                                departmentId,
                                EmployeeStatus.fromString(rs.getString("status")));
                employeesMap.computeIfAbsent(departmentId, _ -> new ArrayList<>()).add(employee);
            }
        }
        SequencedMap<Department, List<Employee>> result = new LinkedHashMap<>();
        for (var entry : departmentMap.entrySet()) {
            result.put(entry.getValue(), employeesMap.getOrDefault(entry.getKey(), List.of()));
        }
        return result;
    }
}
