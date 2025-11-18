package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.ScheduleActivationRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service

public class ScheduleActivationService {
    private final ScheduleActivationRepository repository;

    public ScheduleActivationService(ScheduleActivationRepository repository) {
        this.repository = repository;
    }

    public Map<String, Object> activateSchedule(
            int scheduleId,
            String busIds,
            String driverIds,
            String departureTimes,
            String availableSeats,
            int estimatedDuration
    ) {
        return repository.activateScheduleAndGenerateShifts(
                scheduleId,
                busIds,
                driverIds,
                departureTimes,
                availableSeats,
                estimatedDuration
        );
    }
}
