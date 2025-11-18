package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.ScheduleRevenueReportRepository;
import org.springframework.stereotype.Service;

@Service
public class ScheduleRevenueReportService {
    private final ScheduleRevenueReportRepository repository;

    public ScheduleRevenueReportService(ScheduleRevenueReportRepository repository) {
        this.repository = repository;
    }

    public Object getScheduleRevenueReport() throws Exception {
        return repository.getScheduleRevenueReport();
    }

}
