package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.StudentScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/student-schedules")
public class StudentScheduleController {

    private final StudentScheduleService studentScheduleService;

    public StudentScheduleController(StudentScheduleService studentScheduleService) {
        this.studentScheduleService = studentScheduleService;
    }

    @GetMapping
    public ResponseEntity<Object> getSchedules(
            @RequestParam String city,
            @RequestParam String campus
    ) {
        try {
            Object result = studentScheduleService.getSchedules(city, campus);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching data: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
