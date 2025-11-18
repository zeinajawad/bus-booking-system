package com.example.online_bus_booking.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class TempLocationRepository {
    private final JdbcTemplate jdbcTemplate;

    public TempLocationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Object addTempLocation(int studentId, int cityId, int regionId, String regionDetails, int shiftId) throws Exception {
        String sql = "SELECT add_temp_locations(?, ?, ?, ?, ?) AS result";

        String jsonResult = jdbcTemplate.queryForObject(
                sql,
                new Object[]{studentId, cityId, regionId, regionDetails, shiftId},
                String.class
        );

        if (jsonResult == null) {
            return Map.of("error", "Failed to insert temporary location");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(jsonResult, Object.class);
    }


}
