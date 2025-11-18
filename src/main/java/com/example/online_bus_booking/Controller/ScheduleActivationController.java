package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.ScheduleActivationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("activate-schedule")
public class ScheduleActivationController {
    private final ScheduleActivationService service;

    public ScheduleActivationController(ScheduleActivationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> activateSchedule(
            @RequestParam int scheduleId,
            @RequestParam String busIds,
            @RequestParam String driverIds,
            @RequestParam String departureTimes,
            @RequestParam String availableSeats,
            @RequestParam int estimatedDuration
    ) {
        Map<String, Object> result = service.activateSchedule(
                scheduleId,
                busIds,
                driverIds,
                departureTimes,
                availableSeats,
                estimatedDuration
        );

        return ResponseEntity.ok(result);
    }
}
