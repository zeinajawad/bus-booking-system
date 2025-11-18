package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository

public class BookingShiftRepository {
    private final JdbcTemplate jdbcTemplate;

    public BookingShiftRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object editBookingShift(int bookingId, int studentId, int newShiftId) throws Exception {
        String sql = "SELECT edit_booking_shift(?, ?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                new Object[]{bookingId, studentId, newShiftId},
                String.class
        );

        if (jsonResult == null) {
            return Map.of("error", "No result returned from function");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }
}
