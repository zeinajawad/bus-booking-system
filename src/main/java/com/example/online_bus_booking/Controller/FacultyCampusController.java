package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.FacultyCampusService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/faculty-campuses")
public class FacultyCampusController {
    private final FacultyCampusService facultyCampusService;

    public FacultyCampusController(FacultyCampusService facultyCampusService) {
        this.facultyCampusService = facultyCampusService;
    }

    @GetMapping
    public ResponseEntity<Object> getAllFacultyCampuses() {
        try {
            Object result = facultyCampusService.getAllFacultyCampuses();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching data: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
