package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class AvailableSeatsRepository {
    private final JdbcTemplate jdbcTemplate;

    public AvailableSeatsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String getAvailableSeatsByShift(Integer shiftId) {
        String sql = "SELECT get_available_seats_by_shift(?)::text"; // call the PL/pgSQL function and get JSON as text
        return jdbcTemplate.queryForObject(sql, new Object[]{shiftId}, String.class);
    }

}
