package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.DynamicPricingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/dynamic-pricing")
public class DynamicPricingController {

    private final DynamicPricingService dynamicPricingService;

    public DynamicPricingController(DynamicPricingService dynamicPricingService) {
        this.dynamicPricingService = dynamicPricingService;
    }

    @GetMapping
    public ResponseEntity<Object> getDynamicPrices(@RequestParam int scheduleId) {
        try {
            Object result = dynamicPricingService.getDynamicPricesForSchedule(scheduleId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Error fetching dynamic prices: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
