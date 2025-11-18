package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.CityRepository;
import org.springframework.stereotype.Service;

@Service
public class CityService {
    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public Object getAllCities() throws Exception {
        return cityRepository.getAllCities();
    }
}
