package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.FacultyCampusRepository;
import org.springframework.stereotype.Service;

@Service
public class FacultyCampusService {

    private final FacultyCampusRepository facultyCampusRepository;

    public FacultyCampusService(FacultyCampusRepository facultyCampusRepository) {
        this.facultyCampusRepository = facultyCampusRepository;
    }

    public Object getAllFacultyCampuses() throws Exception {
        return facultyCampusRepository.getAllFacultyCampuses();
    }
}
