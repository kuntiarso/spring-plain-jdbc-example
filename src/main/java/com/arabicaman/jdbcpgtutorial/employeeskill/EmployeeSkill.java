package com.arabicaman.jdbcpgtutorial.employeeskill;

import com.arabicaman.jdbcpgtutorial.core.utility.Strings;
import java.time.LocalDate;

public record EmployeeSkill(
        Long id,
        Long employeeId,
        String skillName,
        Integer proficiencyLevel,
        boolean certified,
        LocalDate certifiedDate) {
    public EmployeeSkill {
        if (Strings.isBlank(skillName))
            throw new IllegalArgumentException("Skill name cannot be null or blank");
        if (proficiencyLevel != null && (proficiencyLevel < 1 || proficiencyLevel > 5)) {
            throw new IllegalArgumentException("Proficiency level must be between 1 and 5");
        }
    }

    public static EmployeeSkill create(
            Long employeeId, String skillName, Integer proficiencyLevel) {
        return new EmployeeSkill(null, employeeId, skillName, proficiencyLevel, false, null);
    }

    public boolean isExpert() {
        return proficiencyLevel != null && proficiencyLevel >= 4;
    }
}
