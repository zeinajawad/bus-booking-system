package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class SelectCityRepository {

    private final JdbcTemplate jdbcTemplate;

    public SelectCityRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object selectCityByName(String cityName) throws Exception {
        String sql = "SELECT select_city2(?) AS result";

        try {
            String jsonResult = jdbcTemplate.queryForObject(sql, new Object[]{cityName}, String.class);

            if (jsonResult == null) {
                return Map.of("error", "City not found: " + cityName);
            }

            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(jsonResult, Object.class);

        } catch (DataAccessException e) {
            return Map.of("error", "Database error: " + e.getMessage());
        }
    }

}
