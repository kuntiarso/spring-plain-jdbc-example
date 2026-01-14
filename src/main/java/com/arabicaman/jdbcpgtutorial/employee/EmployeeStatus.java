package com.arabicaman.jdbcpgtutorial.employee;

public enum EmployeeStatus {
    ACTIVE,
    INACTIVE,
    TERMINATED,
    ON_LEAVE;

    public static EmployeeStatus fromString(String value) {
        if (value == null) return null;
        return switch (value.toUpperCase()) {
            case "ACTIVE" -> ACTIVE;
            case "INACTIVE" -> INACTIVE;
            case "TERMINATED" -> TERMINATED;
            case "ON_LEAVE" -> ON_LEAVE;
            default -> throw new IllegalArgumentException("Unknown employee status: " + value);
        };
    }
}
