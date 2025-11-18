package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.DynamicPricingRepository;
import org.springframework.stereotype.Service;

@Service
public class DynamicPricingService {
    private final DynamicPricingRepository dynamicPricingRepository;

    public DynamicPricingService(DynamicPricingRepository dynamicPricingRepository) {
        this.dynamicPricingRepository = dynamicPricingRepository;
    }

    public Object getDynamicPricesForSchedule(int scheduleId) throws Exception {
        return dynamicPricingRepository.getDynamicPricesForSchedule(scheduleId);
    }
}
