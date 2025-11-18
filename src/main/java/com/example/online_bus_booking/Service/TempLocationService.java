package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.TempLocationRepository;
import org.springframework.stereotype.Service;

@Service
public class TempLocationService {
    private final TempLocationRepository tempLocationRepository;

    public TempLocationService(TempLocationRepository tempLocationRepository) {
        this.tempLocationRepository = tempLocationRepository;
    }

    public Object addTempLocation(int studentId, int cityId, int regionId, String regionDetails, int shiftId) throws Exception {
        return tempLocationRepository.addTempLocation(studentId, cityId, regionId, regionDetails, shiftId);
    }
}
