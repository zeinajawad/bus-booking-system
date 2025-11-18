package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.ChooseCampusService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/choose-campus")
public class ChooseCampusController {
    private final ChooseCampusService chooseCampusService;

    public ChooseCampusController(ChooseCampusService chooseCampusService) {
        this.chooseCampusService = chooseCampusService;
    }

    @GetMapping
    public ResponseEntity<Object> chooseCampus(@RequestParam String name) {
        try {
            Object result = chooseCampusService.chooseCampus(name);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching data: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
