package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class PaymentProcessRepository {
    private final JdbcTemplate jdbcTemplate;

    public PaymentProcessRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object executePayment(int studentId, int bookingId) throws Exception {
        String sql = "SELECT process_bookings_payment(?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(sql,
                new Object[]{studentId, bookingId},
                String.class
        );

        if (jsonResult == null) return Map.of("error", "Failed to process payment");

        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(jsonResult, Object.class);
    }
}
