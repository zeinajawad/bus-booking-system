package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.BookingRegionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/booking-region")
public class BookingRegionController {
    private final BookingRegionService service;

    public BookingRegionController(BookingRegionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Object> editBookingRegion(
            @RequestParam int bookingId,
            @RequestParam int studentId,
            @RequestParam int regionId,
            @RequestParam String regionDetails
    ) {
        try {
            Object result = service.editBookingRegion(bookingId, studentId, regionId, regionDetails);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Error updating booking region: " + e.getMessage()));
        }
    }

}
