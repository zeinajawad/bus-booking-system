package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.AddInactiveScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/schedule-add-inactive")
public class AddInactiveScheduleController {
    private final AddInactiveScheduleService service;

    public AddInactiveScheduleController(AddInactiveScheduleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Object> addInactiveSchedule(
            @RequestParam String scheduleName,
            @RequestParam String type,
            @RequestParam Integer facultyCampusId,
            @RequestParam Integer cityId,
            @RequestParam String daysOfWeek,
            @RequestParam Integer createdBy,
            @RequestParam String startDate,
            @RequestParam String endDate
    ) {
        try {
            String result = service.addInactiveSchedule(
                    scheduleName, type, facultyCampusId, cityId, daysOfWeek, createdBy, startDate, endDate
            );

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

}
