package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.ScheduleUpdateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Date;
import java.util.Map;

@RestController
@RequestMapping("/schedule-update")
public class ScheduleUpdateController {
    private final ScheduleUpdateService scheduleUpdateService;

    public ScheduleUpdateController(ScheduleUpdateService scheduleUpdateService) {
        this.scheduleUpdateService = scheduleUpdateService;
    }

    @PostMapping
    public ResponseEntity<Object> updateSchedule(
            @RequestParam Integer scheduleId,
            @RequestParam(required = false) String scheduleName,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String daysOfWeek,
            @RequestParam(required = false) Date startDate,
            @RequestParam(required = false) Date endDate,
            @RequestParam(required = false) Boolean isActive
    ) {
        try {
            String resultJson = scheduleUpdateService.updateSchedule(
                    scheduleId, scheduleName, type, daysOfWeek, startDate, endDate, isActive
            );
            return ResponseEntity.ok(resultJson);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Error updating schedule: " + e.getMessage()));
        }
    }

}
