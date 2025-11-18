package com.example.online_bus_booking.Repository;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AddInactiveScheduleRepository {
    private final JdbcTemplate jdbcTemplate;

    public AddInactiveScheduleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String addInactiveSchedule(String scheduleName, String type,
                                      Integer facultyCampusId, Integer cityId,
                                      String daysOfWeek, Integer createdBy,
                                      String startDate, String endDate) throws DataAccessException {

        String sql = "SELECT add_inactive_schedule(?, ?, ?, ?, ?, ?, ?::date, ?::date)::text";

        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{scheduleName, type, facultyCampusId, cityId, daysOfWeek, createdBy, startDate, endDate},
                String.class
        );
    }

}
