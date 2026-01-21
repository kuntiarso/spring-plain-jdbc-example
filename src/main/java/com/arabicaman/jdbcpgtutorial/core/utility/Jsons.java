package com.arabicaman.jdbcpgtutorial.core.utility;

import java.util.Map;
import lombok.experimental.UtilityClass;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

@UtilityClass
public class Jsons {
    public Map<String, Object> toMap(String json) {
        if (Strings.isBlank(json)) return Map.of();
        var mapper = new JsonMapper();
        return mapper.readValue(json, new TypeReference<>() {});
    }
}
