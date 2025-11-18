package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.BookingPriceRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingPriceService {
    private final BookingPriceRepository bookingPriceRepository;

    public BookingPriceService(BookingPriceRepository bookingPriceRepository) {
        this.bookingPriceRepository = bookingPriceRepository;
    }

    public Object updateBookingPrice(int studentId, int scheduleId, int bookingId) throws Exception {
        return bookingPriceRepository.updateBookingPrice(studentId, scheduleId, bookingId);
    }

}
