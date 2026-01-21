package com.arabicaman.jdbcpgtutorial.employee.mapper;

import com.arabicaman.jdbcpgtutorial.core.helper.AbstractMapper;
import com.arabicaman.jdbcpgtutorial.department.Department;
import com.arabicaman.jdbcpgtutorial.employee.Employee;
import com.arabicaman.jdbcpgtutorial.employee.EmployeeStatus;
import com.arabicaman.jdbcpgtutorial.employeeskill.EmployeeSkill;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

@Slf4j
public class EmployeeWithDepartmentExtractor extends AbstractMapper
        implements ResultSetExtractor<List<Employee>> {
    @Override
    public List<Employee> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long, Employee> employeeMap = new LinkedHashMap<>();
        Map<Long, Department> departmentMap = new HashMap<>();
        Map<Long, List<EmployeeSkill>> skillsMap = new LinkedHashMap<>();
        while (rs.next()) {
            var employeeId = getEmployeeId(rs);
            if (!employeeMap.containsKey(employeeId)) {
                var employeeDepartmentId = getEmployeeDepartmentId(rs);
                Department department = null;
                if (employeeDepartmentId != null) {
                    department = addDepartmentIfEmpty(rs, departmentMap, employeeDepartmentId);
                }
                var employee =
                        new Employee(
                                employeeId,
                                null,
                                rs.getString("first_name"),
                                rs.getString("last_name"),
                                rs.getString("email"),
                                rs.getBigDecimal("salary"),
                                rs.getDate("hire_date") != null
                                        ? rs.getDate("hire_date").toLocalDate()
                                        : null,
                                employeeDepartmentId,
                                EmployeeStatus.fromString(rs.getString("status")),
                                List.of(),
                                Map.of(),
                                null,
                                null,
                                department,
                                List.of());
                employeeMap.put(employeeId, employee);
                skillsMap.put(employeeId, new ArrayList<>());
            }
            addSkill(rs, employeeId, skillsMap);
        }
        return listEmployees(employeeMap, skillsMap);
    }
}
