package com.arabicaman.jdbcpgtutorial.department;

import com.arabicaman.jdbcpgtutorial.core.utility.Strings;
import java.time.OffsetDateTime;
import java.util.Map;

public record Department(
        Long id,
        String name,
        String code,
        Map<String, Object> metadata,
        OffsetDateTime createdTs,
        OffsetDateTime lastUpdatedTs) {
    public Department {
        if (Strings.isBlank(name))
            throw new IllegalArgumentException("Department name cannot be null or blank");
        if (Strings.isBlank(code))
            throw new IllegalArgumentException("Department code cannot be null or blank");
    }

    public static Department create(String name, String code, Map<String, Object> metadata) {
        return new Department(null, name, code, metadata, null, null);
    }

    public Department withName(String name) {
        return new Department(id, name, code, metadata, createdTs, lastUpdatedTs);
    }

    public Department withMetadata(Map<String, Object> metadata) {
        return new Department(id, name, code, metadata, createdTs, lastUpdatedTs);
    }
}
