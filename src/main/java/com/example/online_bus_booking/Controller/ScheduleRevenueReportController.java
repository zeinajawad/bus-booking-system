package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.ScheduleRevenueReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/schedule-revenue-report")
public class ScheduleRevenueReportController {
    private final ScheduleRevenueReportService service;

    public ScheduleRevenueReportController(ScheduleRevenueReportService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Object> getScheduleRevenueReport() {
        try {
            Object result = service.getScheduleRevenueReport();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching report: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
