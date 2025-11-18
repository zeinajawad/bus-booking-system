package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookingPriceRepository {
    private final JdbcTemplate jdbcTemplate;

    public BookingPriceRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object updateBookingPrice(int studentId, int scheduleId, int bookingId) throws Exception {
        String sql = "SELECT update_booking_price_by_schedule(?, ?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                new Object[]{studentId, scheduleId, bookingId},
                String.class
        );

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }

}
