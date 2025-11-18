package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.CancelBookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/cancel-booking")
public class CancelBookingController {
    private final CancelBookingService service;

    public CancelBookingController(CancelBookingService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Object> cancelBooking(
            @RequestParam int studentId,
            @RequestParam int bookingId,
            @RequestParam(required = false) String cancellationReason
    ) {
        try {
            Object result = service.cancelBooking(studentId, bookingId, cancellationReason);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Error cancelling booking: " + e.getMessage()));
        }
    }
}
