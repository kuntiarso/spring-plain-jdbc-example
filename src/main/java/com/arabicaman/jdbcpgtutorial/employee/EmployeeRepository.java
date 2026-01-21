package com.arabicaman.jdbcpgtutorial.employee;

import com.arabicaman.jdbcpgtutorial.employee.projection.EmployeeSummary;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class EmployeeRepository {
    private final JdbcClient jdbcClient;

    /** Query for a single value */
    public Long count() {
        return jdbcClient.sql("select count(*) from employee").query(Long.class).single();
    }

    public Long countByStatus(EmployeeStatus status) {
        return jdbcClient
                .sql("select count(*) from employee where status = :status")
                .param("status", status.name())
                .query(Long.class)
                .single();
    }

    public Optional<String> findEmailById(Long id) {
        return jdbcClient
                .sql("select email from employee where id = :id")
                .param("id", id)
                .query(String.class)
                .optional();
    }

    public BigDecimal getAverageSalary() {
        return jdbcClient
                .sql("select avg(salary) from employee where status = 'ACTIVE'")
                .query(BigDecimal.class)
                .single();
    }

    /** Query for a list */
    public List<String> findEmails() {
        return jdbcClient
                .sql("select email from employee order by email")
                .query(String.class)
                .list();
    }

    public List<Long> findIdsByDepartment(Long departmentId) {
        return jdbcClient
                .sql("select id from employee where department_id = :departmentId")
                .param("departmentId", departmentId)
                .query(Long.class)
                .list();
    }

    /** Query with row mapping */
    public Optional<Employee> findById(Long id) {
        return jdbcClient
                .sql(
                        """
                                select id, first_name, last_name, email, salary, hire_date, department_id, status
                                from employee where id = :id
                                """)
                .param("id", id)
                .query(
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
                                        EmployeeStatus.fromString(rs.getString("status"))))
                .optional();
    }

    public List<Employee> findAll() {
        return jdbcClient
                .sql(
                        """
                                select id, first_name, last_name, email, salary, hire_date, department_id, status
                                from employee order by last_name, first_name
                                """)
                .query(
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
                                        EmployeeStatus.fromString(rs.getString("status"))))
                .list();
    }

    /** Query with projection */
    public List<EmployeeSummary> findSummaries() {
        return jdbcClient
                .sql(
                        """
                                select id, first_name, last_name, email
                                from employee order by last_name, first_name
                                """)
                .query(EmployeeSummary.class)
                .list();
    }

    public Optional<EmployeeSummary> findSummaryById(Long id) {
        return jdbcClient
                .sql(
                        """
                                select id, first_name, last_name, email
                                from employee where id = :id
                                """)
                .param("id", id)
                .query(EmployeeSummary.class)
                .optional();
    }

    /** Update operation */
    public int updateSalary(Long id, BigDecimal salary) {
        return jdbcClient
                .sql(
                        """
                                update employee
                                set salary = :salary
                                where id = :id
                                """)
                .param("salary", salary)
                .param("id", id)
                .update();
    }

    public int updateStatus(Long id, EmployeeStatus status) {
        return jdbcClient
                .sql(
                        """
                                update employee
                                set status = :status
                                where id = :id
                                """)
                .param("status", status.name())
                .param("id", id)
                .update();
    }

    public int deleteById(Long id) {
        return jdbcClient.sql("delete from employee where id = :id").param("id", id).update();
    }

    /** Insert operation */
    public int insert(Employee employee) {
        return jdbcClient
                .sql(
                        """
                                insert into employee (first_name, last_name, email, salary, hire_date, department_id, status)
                                values (:firstName, :lastName, :email, :slaary, :hireDate, :departmentId, :status)
                                """)
                .param("firstName", employee.firstName())
                .param("lastName", employee.lastName())
                .param("email", employee.email())
                .param("salary", employee.salary())
                .param("hireDate", employee.hireDate())
                .param("departmentId", employee.departmentId())
                .param("status", employee.status().name())
                .update();
    }

    /** Parameter source as Map */
    public List<Employee> findByFilters(Map<String, Object> filters) {
        return jdbcClient
                .sql(
                        """
                                select id, first_name, last_name, email, salary, hire_date, department_id, status
                                from employee
                                where (:status is null or status = :status)
                                and (:departmentId is null or department_id = :departmentId)
                                order by last_name, first_name
                                """)
                .param(filters)
                .query(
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
                                        EmployeeStatus.fromString(rs.getString("status"))))
                .list();
    }

    public List<Employee> searchEmployee(Map<String, Object> filters) {
        StringBuilder sql =
                new StringBuilder(
                        """
                                select id, first_name, last_name, email, salary, hire_date, department_id, status
                                from employee
                                where 1 = 1
                                """);
        Map<String, Object> params = new HashMap<>();
        if (filters.containsKey("status")) {
            sql.append(" and status = :status");
            params.put("status", ((EmployeeStatus) filters.get("status")).name());
        }
        if (filters.containsKey("departmentId")) {
            sql.append(" and department_id = :departmentId");
            params.put("departmentId", filters.get("departmentId"));
        }
        if (filters.containsKey("minSalary")) {
            sql.append(" and salary >= :minSalary");
            params.put("minSalary", filters.get("minSalary"));
        }
        var spec = jdbcClient.sql(sql.toString());
        params.forEach(spec::param);
        return spec.query(Employee.class).list();
    }
}
