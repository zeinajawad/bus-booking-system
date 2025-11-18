package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.ScheduleUpdateRepository;
import org.springframework.stereotype.Service;

import java.sql.Date;

@Service

public class ScheduleUpdateService {
    private final ScheduleUpdateRepository scheduleUpdateRepository;

    public ScheduleUpdateService(ScheduleUpdateRepository scheduleUpdateRepository) {
        this.scheduleUpdateRepository = scheduleUpdateRepository;
    }

    public String updateSchedule(
            Integer scheduleId,
            String scheduleName,
            String type,
            String daysOfWeek,
            Date startDate,
            Date endDate,
            Boolean isActive
    ) {
        if (scheduleId == null) {
            throw new IllegalArgumentException("scheduleId cannot be null");
        }
        return scheduleUpdateRepository.updateSchedule(scheduleId, scheduleName, type, daysOfWeek, startDate, endDate, isActive);
    }

}
