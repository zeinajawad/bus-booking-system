package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.BookingPriceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bookings")
public class BookingPriceController {
    private final BookingPriceService bookingPriceService;

    public BookingPriceController(BookingPriceService bookingPriceService) {
        this.bookingPriceService = bookingPriceService;
    }

    @PostMapping
    public ResponseEntity<Object> updateBookingPrice(
            @RequestParam int studentId,
            @RequestParam int scheduleId,
            @RequestParam int bookingId
    ) {
        try {
            Object result = bookingPriceService.updateBookingPrice(studentId, scheduleId, bookingId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error updating booking price: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }

}
