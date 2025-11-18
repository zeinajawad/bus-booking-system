package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/process")
    public ResponseEntity<Object> processPayment(
            @RequestParam int studentId,
            @RequestParam int bookingId
    ) {
        try {
            Object result = paymentService.processPayment(studentId, bookingId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, String> errorBody = Map.of("error", "Payment processing failed: " + e.getMessage());
            return ResponseEntity.status(500).body(errorBody);
        }
    }
}
