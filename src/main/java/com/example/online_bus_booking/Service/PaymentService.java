package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Object processPayment(int studentId, int bookingId) throws Exception {
        return paymentRepository.processPayment(studentId, bookingId);
    }
}
