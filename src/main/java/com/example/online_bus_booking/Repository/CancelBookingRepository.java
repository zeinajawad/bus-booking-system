package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class CancelBookingRepository {

    private final JdbcTemplate jdbcTemplate;

    public CancelBookingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object cancelBooking(int studentId, int bookingId, String cancellationReason) throws Exception {
        String sql = "SELECT cancel_booking(?, ?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                new Object[]{studentId, bookingId, cancellationReason},
                String.class
        );

        if (jsonResult == null) {
            return Map.of("error", "No result returned from function");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }
}
