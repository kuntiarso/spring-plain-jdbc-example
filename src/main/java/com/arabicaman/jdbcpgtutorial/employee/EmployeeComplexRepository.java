package com.arabicaman.jdbcpgtutorial.employee;

import com.arabicaman.jdbcpgtutorial.employee.mapper.EmployeeWithDepartmentExtractor;
import com.arabicaman.jdbcpgtutorial.employee.mapper.EmployeeWithSkillsExtractor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class EmployeeComplexRepository {
    private final JdbcClient jdbcClient;

    public List<Employee> findEmployeesWithSkills() {
        return jdbcClient
                .sql(
                        """
                            select
                                e.id as employee_id,
                                e.first_name,
                                e.last_name,
                                e.email,
                                e.salary,
                                e.hire_date,
                                e.department_id as employee_department_id,
                                e.status,
                                s.id as employee_skill_id,
                                s.skill_name,
                                s.proficiency_level,
                                s.certified,
                                s.certified_date
                            from employee e
                            left join employee_skill s on e.id = s.employee_id
                            order by e.last_name, e.first_name, s.skill_name
                        """)
                .query(new EmployeeWithSkillsExtractor());
    }

    public Optional<Employee> findEmployeeWithSkillsById(Long id) {
        List<Employee> result =
                jdbcClient
                        .sql(
                                """
                        select
                            e.id as employee_id,
                            e.first_name,
                            e.last_name,
                            e.email,
                            e.salary,
                            e.hire_date,
                            e.department_id as employee_department_id,
                            e.status,
                            s.id as employee_skill_id,
                            s.skill_name,
                            s.proficiency_level,
                            s.certified,
                            s.certified_date
                        from employee e
                        left join employee_skill s on e.id = s.employee_id
                        where e.id = :employeeId
                        order by s.skill_name
                        """)
                        .param("employeeId", id)
                        .query(new EmployeeWithSkillsExtractor());
        return result.isEmpty() ? Optional.empty() : Optional.of(result.getFirst());
    }

    public List<Employee> findEmployeesWithDepartmentAndSkills() {
        return jdbcClient
                .sql(
                        """
                            select
                                e.id as employee_id,
                                e.first_name,
                                e.last_name,
                                e.email,
                                e.salary,
                                e.hire_date,
                                e.department_id as employee_department_id,
                                e.status,
                                d.id as department_id,
                                d.name as department_name,
                                d.code as department_code,
                                s.id as employee_skill_id,
                                s.skill_name,
                                s.proficiency_level,
                                s.certified,
                                s.certified_date
                            from employee e
                            left join department d on e.department_id = d.id
                            left join employee_skill s on e.id = s.employee_id
                            order by e.last_name, e.first_name, s.skill_name
                        """)
                .query(new EmployeeWithDepartmentExtractor());
    }

    public Map<String, Long> countEmployeesByStatus() {
        return jdbcClient
                .sql(
                        """
                    select
                        status,
                        count(*) as count
                    from employee
                    group by status
                    order by status
                """)
                .query(
                        rs -> {
                            Map<String, Long> result = new LinkedHashMap<>();
                            while (rs.next()) {
                                result.put(rs.getString("status"), rs.getLong("count"));
                            }
                            return result;
                        });
    }

    public void streamEmployees(Consumer<Employee> consumer) {
        jdbcClient
                .sql(
                        """
                select
                    id as employee_id,
                    first_name,
                    last_name,
                    email,
                    salary,
                    hire_date,
                    department_id as employee_department_id,
                    status
                from employee
                order by id
                """)
                .query(
                        rs -> {
                            var employee =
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
                            consumer.accept(employee);
                        });
    }
}
