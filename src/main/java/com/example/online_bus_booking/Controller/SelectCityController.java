package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.SelectCityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/select-city")
public class SelectCityController {

    private final SelectCityService selectCityService;

    public SelectCityController(SelectCityService selectCityService) {
        this.selectCityService = selectCityService;
    }

    @GetMapping
    public ResponseEntity<Object> selectCity(@RequestParam String name) {
        try {
            Object result = selectCityService.selectCity(name);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching data: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
