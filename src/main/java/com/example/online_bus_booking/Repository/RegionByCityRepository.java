package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class RegionByCityRepository {
    private final JdbcTemplate jdbcTemplate;

    public RegionByCityRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object getRegionsByCity(int cityId) throws Exception {
        String sql = "SELECT get_regions_by_city(?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(sql, new Object[]{cityId}, String.class);

        if (jsonResult == null) {
            return Map.of("error", "No regions found for city ID: " + cityId);
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }
}
