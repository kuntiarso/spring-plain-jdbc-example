package com.arabicaman.jdbcpgtutorial.core.helper;

import com.arabicaman.jdbcpgtutorial.department.Department;
import com.arabicaman.jdbcpgtutorial.employee.Employee;
import com.arabicaman.jdbcpgtutorial.employeeskill.EmployeeSkill;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class AbstractMapper {
    public List<Employee> listEmployees(
            Map<Long, Employee> employeeMap, Map<Long, List<EmployeeSkill>> skillsMap) {
        List<Employee> employees = new ArrayList<>();
        for (var entry : employeeMap.entrySet()) {
            var employee = entry.getValue();
            var skills = skillsMap.get(entry.getKey());
            employees.add(employee.withSkills(skills));
        }
        return employees;
    }

    public void addSkill(ResultSet rs, Long employeeId, Map<Long, List<EmployeeSkill>> skillsMap)
            throws SQLException {
        var skillId = getSkillId(rs);
        if (skillId != null) {
            var skill =
                    new EmployeeSkill(
                            skillId,
                            employeeId,
                            rs.getString("skill_name"),
                            rs.getInt("proficiency_level"),
                            rs.getBoolean("certified"),
                            rs.getDate("certified_date") != null
                                    ? rs.getDate("certified_date").toLocalDate()
                                    : null);
            skillsMap.get(employeeId).add(skill);
        }
    }

    public Department addDepartmentIfEmpty(
            ResultSet rs, Map<Long, Department> departmentMap, Long employeeDepartmentId) {
        return departmentMap.computeIfAbsent(
                employeeDepartmentId,
                id -> {
                    try {
                        return new Department(
                                id,
                                rs.getString("department_name"),
                                rs.getString("department_code"),
                                Map.of(),
                                null,
                                null);
                    } catch (SQLException ex) {
                        log.error("Error occurred while extracting department", ex);
                        throw new IllegalArgumentException(ex.getLocalizedMessage());
                    }
                });
    }

    public Long getEmployeeId(ResultSet rs) throws SQLException {
        return rs.getLong("employee_id");
    }

    public Long getEmployeeDepartmentId(ResultSet rs) throws SQLException {
        return rs.getObject("employee_department_id", Long.class);
    }

    private Long getSkillId(ResultSet rs) throws SQLException {
        return rs.getObject("employee_skill_id", Long.class);
    }
}
