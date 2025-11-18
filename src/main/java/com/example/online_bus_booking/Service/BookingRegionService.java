package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.BookingRegionRepository;
import org.springframework.stereotype.Service;

@Service

public class BookingRegionService {
    private final BookingRegionRepository repository;

    public BookingRegionService(BookingRegionRepository repository) {
        this.repository = repository;
    }

    public Object editBookingRegion(int bookingId, int studentId, int regionId, String regionDetails) throws Exception {
        return repository.editBookingRegion(bookingId, studentId, regionId, regionDetails);
    }
}
