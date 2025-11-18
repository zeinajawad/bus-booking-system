package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.RegionByCityRepository;
import org.springframework.stereotype.Service;

@Service
public class RegionByCityService {
    private final RegionByCityRepository regionByCityRepository;

    public RegionByCityService(RegionByCityRepository regionByCityRepository) {
        this.regionByCityRepository = regionByCityRepository;
    }

    public Object getRegionsByCity(int cityId) throws Exception {
        return regionByCityRepository.getRegionsByCity(cityId);
    }

}
