package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository

public class BookingRegionRepository {
    private final JdbcTemplate jdbcTemplate;

    public BookingRegionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object editBookingRegion(int bookingId, int studentId, int regionId, String regionDetails) throws Exception {
        String sql = "SELECT edit_booking_region(?, ?, ?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                new Object[]{bookingId, studentId, regionId, regionDetails},
                String.class
        );

        if (jsonResult == null) {
            return Map.of("error", "No result returned from DB");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }
}
