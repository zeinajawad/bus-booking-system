package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.TempLocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/temp-location")
public class TempLocationController {
    private final TempLocationService tempLocationService;

    public TempLocationController(TempLocationService tempLocationService) {
        this.tempLocationService = tempLocationService;
    }

    @PostMapping
    public ResponseEntity<Object> addTempLocation(
            @RequestParam int studentId,
            @RequestParam int cityId,
            @RequestParam int regionId,
            @RequestParam String regionDetails,
            @RequestParam int shiftId
    ) {
        try {
            Object result = tempLocationService.addTempLocation(studentId, cityId, regionId, regionDetails, shiftId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error inserting temporary location: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
