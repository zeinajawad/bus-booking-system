package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.RegionByCityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/regions-by-city")
public class RegionByCityController {
    private final RegionByCityService regionByCityService;

    public RegionByCityController(RegionByCityService regionByCityService) {
        this.regionByCityService = regionByCityService;
    }

    @GetMapping
    public ResponseEntity<Object> getRegions(@RequestParam int cityId) {
        try {
            Object result = regionByCityService.getRegionsByCity(cityId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching data: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
