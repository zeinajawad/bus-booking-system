package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.AvailableSeatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/available-seats")
public class AvailableSeatsController {
    private final AvailableSeatsService availableSeatsService;

    public AvailableSeatsController(AvailableSeatsService availableSeatsService) {
        this.availableSeatsService = availableSeatsService;
    }

    @GetMapping
    public ResponseEntity<Object> getAvailableSeats(@RequestParam Integer shiftId) {
        try {
            String resultJson = availableSeatsService.getAvailableSeats(shiftId);
            return ResponseEntity.ok(resultJson);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Error fetching data: " + e.getMessage()));
        }
    }
}
