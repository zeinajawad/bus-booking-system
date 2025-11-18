package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.AvailableSeatsRepository;
import org.springframework.stereotype.Service;

@Service
public class AvailableSeatsService {

    private final AvailableSeatsRepository availableSeatsRepository;

    public AvailableSeatsService(AvailableSeatsRepository availableSeatsRepository) {
        this.availableSeatsRepository = availableSeatsRepository;
    }

    public String getAvailableSeats(Integer shiftId) {
        if (shiftId == null) {
            throw new IllegalArgumentException("shiftId cannot be null");
        }
        return availableSeatsRepository.getAvailableSeatsByShift(shiftId);
    }
}
