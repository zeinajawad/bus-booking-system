package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.AddInactiveScheduleRepository;
import org.springframework.stereotype.Service;

@Service
public class AddInactiveScheduleService {
    private final AddInactiveScheduleRepository repository;

    public AddInactiveScheduleService(AddInactiveScheduleRepository repository) {
        this.repository = repository;
    }

    public String addInactiveSchedule(String scheduleName, String type,
                                      Integer facultyCampusId, Integer cityId,
                                      String daysOfWeek, Integer createdBy,
                                      String startDate, String endDate) throws Exception {

        return repository.addInactiveSchedule(
                scheduleName, type, facultyCampusId, cityId, daysOfWeek, createdBy, startDate, endDate
        );
    }
}
