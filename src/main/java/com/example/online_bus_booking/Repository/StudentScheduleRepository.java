package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class StudentScheduleRepository {
    private final JdbcTemplate jdbcTemplate;

    public StudentScheduleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object getSchedules(String cityName, String campusName) throws Exception {
        String sql = "SELECT get_schedule_ids_by_city_campus(?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(sql, new Object[]{cityName, campusName}, String.class);

        if (jsonResult == null) {
            return Map.of("error", "No schedules found for city '" + cityName + "' and campus '" + campusName + "'");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }
}
