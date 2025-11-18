package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.SelectCityRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class SelectCityService {
    private final SelectCityRepository selectCityRepository;

    public SelectCityService(SelectCityRepository selectCityRepository) {
        this.selectCityRepository = selectCityRepository;
    }

    public Object selectCity(String cityName) throws Exception {
        return selectCityRepository.selectCityByName(cityName);
    }
}
