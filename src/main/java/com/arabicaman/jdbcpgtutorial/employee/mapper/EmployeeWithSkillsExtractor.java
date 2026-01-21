package com.arabicaman.jdbcpgtutorial.employee.mapper;

import com.arabicaman.jdbcpgtutorial.core.helper.AbstractMapper;
import com.arabicaman.jdbcpgtutorial.employee.Employee;
import com.arabicaman.jdbcpgtutorial.employee.EmployeeStatus;
import com.arabicaman.jdbcpgtutorial.employeeskill.EmployeeSkill;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

public class EmployeeWithSkillsExtractor extends AbstractMapper
        implements ResultSetExtractor<List<Employee>> {
    @Override
    public List<Employee> extractData(ResultSet rs) throws SQLException, DataAccessException {
        Map<Long, Employee> employeeMap = new LinkedHashMap<>();
        Map<Long, List<EmployeeSkill>> skillsMap = new LinkedHashMap<>();
        while (rs.next()) {
            var employeeId = getEmployeeId(rs);
            if (!employeeMap.containsKey(employeeId)) {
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
                                getEmployeeDepartmentId(rs),
                                EmployeeStatus.fromString(rs.getString("status")));
                employeeMap.put(employeeId, employee);
                skillsMap.put(employeeId, new ArrayList<>());
            }
            addSkill(rs, employeeId, skillsMap);
        }
        return listEmployees(employeeMap, skillsMap);
    }
}
