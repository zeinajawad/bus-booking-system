package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.BookingShiftRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingShiftService {
    private final BookingShiftRepository repository;

    public BookingShiftService(BookingShiftRepository repository) {
        this.repository = repository;
    }

    public Object editBookingShift(int bookingId, int studentId, int newShiftId) throws Exception {
        return repository.editBookingShift(bookingId, studentId, newShiftId);
    }
}
