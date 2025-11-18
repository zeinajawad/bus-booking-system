package com.example.online_bus_booking.Controller;

import com.example.online_bus_booking.Service.PaymentProcessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/payment-process")
public class PaymentProcessController {

    private final PaymentProcessService paymentProcessService;

    public PaymentProcessController(PaymentProcessService paymentProcessService) {
        this.paymentProcessService = paymentProcessService;
    }

    @PostMapping
    public ResponseEntity<Object> executePayment(
            @RequestParam int studentId,
            @RequestParam int bookingId
    ) {
        try {
            Object result = paymentProcessService.executePayment(studentId, bookingId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Payment failed: " + e.getMessage()));
        }
    }
}
