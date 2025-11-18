package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.DailyBookingsReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/daily-bookings-report")
public class DailyBookingsReportController {
    private final DailyBookingsReportService service;

    public DailyBookingsReportController(DailyBookingsReportService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Object> getDailyBookingsReport() {
        try {
            Object result = service.getDailyBookingsReport();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching daily bookings report: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
