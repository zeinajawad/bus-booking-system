package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class DailyBookingsReportRepository {
    private final JdbcTemplate jdbcTemplate;

    public DailyBookingsReportRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object getDailyBookingsReport() throws Exception {
        String sql = "SELECT get_daily_bookings_report() AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                String.class
        );

        if (jsonResult == null) {
            return Map.of("error", "No bookings found.");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }

}
