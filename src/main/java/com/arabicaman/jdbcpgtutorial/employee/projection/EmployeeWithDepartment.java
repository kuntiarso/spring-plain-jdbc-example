package com.arabicaman.jdbcpgtutorial.employee.projection;

public record EmployeeWithDepartment(
        Long id,
        String firstName,
        String lastName,
        String email,
        String departmentName,
        String departmentCode) {}
