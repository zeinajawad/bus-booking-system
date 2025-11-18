package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.DailyBookingsReportRepository;
import org.springframework.stereotype.Service;

@Service
public class DailyBookingsReportService {
    private final DailyBookingsReportRepository repository;

    public DailyBookingsReportService(DailyBookingsReportRepository repository) {
        this.repository = repository;
    }

    public Object getDailyBookingsReport() throws Exception {
        return repository.getDailyBookingsReport();
    }
}
