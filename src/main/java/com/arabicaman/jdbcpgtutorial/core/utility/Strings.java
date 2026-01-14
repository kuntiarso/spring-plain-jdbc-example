package com.arabicaman.jdbcpgtutorial.core.utility;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Strings {
    public boolean isBlank(String str) {
        return str == null || str.isBlank();
    }
}
