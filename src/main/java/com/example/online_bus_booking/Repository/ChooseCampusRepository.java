package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ChooseCampusRepository {

    private final JdbcTemplate jdbcTemplate;

    public ChooseCampusRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object chooseCampusByName(String name) throws Exception {
        String sql = "SELECT select_faculty_campus2(?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(sql, new Object[]{name}, String.class);

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }


}
