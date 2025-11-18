package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.FilteredScheduleRepository;
import org.springframework.stereotype.Service;

@Service
public class FilteredScheduleService {
    private final FilteredScheduleRepository filteredScheduleRepository;

    public FilteredScheduleService(FilteredScheduleRepository filteredScheduleRepository) {
        this.filteredScheduleRepository = filteredScheduleRepository;
    }

    public Object getFilteredSchedules(String city, String campus, Integer scheduleId) throws Exception {
        return filteredScheduleRepository.getFilteredSchedules(city, campus, scheduleId);
    }

}
