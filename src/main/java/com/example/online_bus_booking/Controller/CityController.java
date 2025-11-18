package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.CityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/cities")
public class CityController {
    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping
    public ResponseEntity<Object> getAllCities() {
        try {
            Object result = cityService.getAllCities();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching data: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
