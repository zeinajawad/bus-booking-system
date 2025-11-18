package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.CancelBookingRepository;
import org.springframework.stereotype.Service;

@Service
public class CancelBookingService {
    private final CancelBookingRepository repository;

    public CancelBookingService(CancelBookingRepository repository) {
        this.repository = repository;
    }

    public Object cancelBooking(int studentId, int bookingId, String cancellationReason) throws Exception {
        return repository.cancelBooking(studentId, bookingId, cancellationReason);
    }
}
