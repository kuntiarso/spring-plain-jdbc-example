package com.arabicaman.jdbcpgtutorial.employee;

import com.arabicaman.jdbcpgtutorial.core.utility.Strings;
import com.arabicaman.jdbcpgtutorial.department.Department;
import com.arabicaman.jdbcpgtutorial.employeeskill.EmployeeSkill;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record Employee(
        Long id,
        UUID uuid,
        String firstName,
        String lastName,
        String email,
        BigDecimal salary,
        LocalDate hireDate,
        Long departmentId,
        EmployeeStatus status,
        List<String> tags,
        Map<String, Object> profile,
        OffsetDateTime createdTs,
        OffsetDateTime lastUpdatedTs,
        // objects for relation
        Department department,
        List<EmployeeSkill> skills) {
    public Employee {
        if (Strings.isBlank(firstName))
            throw new IllegalArgumentException("Employee first name cannot be null or blank");
        if (Strings.isBlank(lastName))
            throw new IllegalArgumentException("Employee last name cannot be null or blank");
        if (Strings.isBlank(email))
            throw new IllegalArgumentException("Employee email cannot be null or blank");
        if (salary == null) status = EmployeeStatus.ACTIVE;
        if (tags == null) tags = List.of();
        if (skills == null) skills = List.of();
    }

    public Employee(
            Long id,
            String firstName,
            String lastName,
            String email,
            BigDecimal salary,
            LocalDate hireDate,
            Long departmentId,
            EmployeeStatus status) {
        this(
                id,
                null,
                firstName,
                lastName,
                email,
                salary,
                hireDate,
                departmentId,
                status,
                List.of(),
                Map.of(),
                null,
                null,
                null,
                List.of());
    }

    public static Employee create(
            String firstName,
            String lastName,
            String email,
            BigDecimal salary,
            LocalDate hireDate,
            Long departmentId) {
        return new Employee(
                null,
                null,
                firstName,
                lastName,
                email,
                salary,
                hireDate,
                departmentId,
                EmployeeStatus.ACTIVE,
                List.of(),
                Map.of(),
                null,
                null,
                null,
                List.of());
    }

    public String fullName() {
        return firstName + " " + lastName;
    }

    public boolean isActive() {
        return status == EmployeeStatus.ACTIVE;
    }

    public Employee withSalary(BigDecimal salary) {
        return new Employee(
                id,
                uuid,
                firstName,
                lastName,
                email,
                salary,
                hireDate,
                departmentId,
                status,
                tags,
                profile,
                createdTs,
                lastUpdatedTs,
                department,
                skills);
    }

    public Employee withStatus(EmployeeStatus status) {
        return new Employee(
                id,
                uuid,
                firstName,
                lastName,
                email,
                salary,
                hireDate,
                departmentId,
                status,
                tags,
                profile,
                createdTs,
                lastUpdatedTs,
                department,
                skills);
    }

    public Employee withDepartment(Department department) {
        return new Employee(
                id,
                uuid,
                firstName,
                lastName,
                email,
                salary,
                hireDate,
                departmentId,
                status,
                tags,
                profile,
                createdTs,
                lastUpdatedTs,
                department,
                skills);
    }

    public Employee withSkills(List<EmployeeSkill> skills) {
        return new Employee(
                id,
                uuid,
                firstName,
                lastName,
                email,
                salary,
                hireDate,
                departmentId,
                status,
                tags,
                profile,
                createdTs,
                lastUpdatedTs,
                department,
                skills);
    }
}
