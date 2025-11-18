package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class DynamicPricingRepository {
    private final JdbcTemplate jdbcTemplate;

    public DynamicPricingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object getDynamicPricesForSchedule(int scheduleId) throws Exception {
        String sql = "SELECT get_dynamic_prices_for_schedule(?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                new Object[]{scheduleId},
                String.class
        );

        if (jsonResult == null) {
            return Map.of("error", "No dynamic pricing found for schedule ID: " + scheduleId);
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }
}
