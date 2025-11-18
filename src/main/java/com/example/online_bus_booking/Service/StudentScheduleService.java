package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.StudentScheduleRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentScheduleService {
    private final StudentScheduleRepository studentScheduleRepository;

    public StudentScheduleService(StudentScheduleRepository studentScheduleRepository) {
        this.studentScheduleRepository = studentScheduleRepository;
    }

    public Object getSchedules(String cityName, String campusName) throws Exception {
        return studentScheduleRepository.getSchedules(cityName, campusName);
    }

}
