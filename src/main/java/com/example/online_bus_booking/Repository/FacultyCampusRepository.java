package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FacultyCampusRepository {
    private final JdbcTemplate jdbcTemplate;

    public FacultyCampusRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object getAllFacultyCampuses() throws Exception {
        String sql = "SELECT get_all_faculty_campuses() AS result";

        String jsonResult = jdbcTemplate.queryForObject(sql, String.class);

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class); // could be List<String> or Map
    }

}
