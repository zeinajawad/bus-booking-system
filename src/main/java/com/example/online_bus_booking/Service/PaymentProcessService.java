package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.PaymentProcessRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentProcessService {
    private final PaymentProcessRepository paymentProcessRepository;

    public PaymentProcessService(PaymentProcessRepository paymentProcessRepository) {
        this.paymentProcessRepository = paymentProcessRepository;
    }

    public Object executePayment(int studentId, int bookingId) throws Exception {
        return paymentProcessRepository.executePayment(studentId, bookingId);
    }
}
