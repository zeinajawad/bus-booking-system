package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.FilteredScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/filtered-schedules")
public class FilteredScheduleController {
    private final FilteredScheduleService filteredScheduleService;

    public FilteredScheduleController(FilteredScheduleService filteredScheduleService) {
        this.filteredScheduleService = filteredScheduleService;
    }

    @GetMapping
    public ResponseEntity<Object> getFilteredSchedules(
            @RequestParam String city,
            @RequestParam String campus,
            @RequestParam(required = false) Integer scheduleId
    ) {
        try {
            Object result = filteredScheduleService.getFilteredSchedules(city, campus, scheduleId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching data: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
