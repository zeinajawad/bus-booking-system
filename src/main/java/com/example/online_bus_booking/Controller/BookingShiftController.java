package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.BookingShiftService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/booking-shift")
public class BookingShiftController {
    private final BookingShiftService service;

    public BookingShiftController(BookingShiftService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Object> editBookingShift(
            @RequestParam int bookingId,
            @RequestParam int studentId,
            @RequestParam int newShiftId
    ) {
        try {
            Object result = service.editBookingShift(bookingId, studentId, newShiftId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Error updating shift: " + e.getMessage()));
        }
    }
}
