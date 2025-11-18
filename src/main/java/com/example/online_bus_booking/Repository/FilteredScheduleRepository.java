package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class FilteredScheduleRepository {
    private final JdbcTemplate jdbcTemplate;

    public FilteredScheduleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object getFilteredSchedules(String city, String campus, Integer scheduleId) throws Exception {
        String sql = "SELECT get_schedules_by_city_campus2(?, ?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                new Object[]{city, campus, scheduleId},
                String.class
        );

        if (jsonResult == null) {
            return Map.of("error", "No schedules found for the given filters");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }
}
