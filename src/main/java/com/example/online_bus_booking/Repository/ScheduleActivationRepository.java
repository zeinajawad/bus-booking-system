package com.example.online_bus_booking.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository

public class ScheduleActivationRepository {

    private final JdbcTemplate jdbcTemplate;

    public ScheduleActivationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Calls the PostgreSQL function generate_shifts_round_robin
     */
    public Map<String, Object> activateScheduleAndGenerateShifts(
            int scheduleId,
            String busIds,
            String driverIds,
            String departureTimes,
            String availableSeats,
            int estimatedDuration
    ) {
        String sql = "SELECT generate_shifts_round_robin(?, ?, ?, ?, ?, ?) AS result";

        return jdbcTemplate.queryForMap(sql,
                scheduleId,
                busIds,
                driverIds,
                departureTimes,
                availableSeats,
                estimatedDuration
        );
    }
}
