package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Time;
import java.util.Map;

@Repository

public class ScheduleUpdateRepository {
    private final JdbcTemplate jdbcTemplate;

    public ScheduleUpdateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String updateSchedule(
            Integer scheduleId,
            String scheduleName,
            String type,
            String daysOfWeek,
            java.sql.Date startDate,
            java.sql.Date endDate,
            Boolean isActive
    ) {
        String sql = "SELECT update_schedule(?, ?, ?, ?, ?, ?, ?)::text";
        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{scheduleId, scheduleName, type, daysOfWeek, startDate, endDate, isActive},
                String.class
        );
    }


}
