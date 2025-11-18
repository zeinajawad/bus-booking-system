package com.example.online_bus_booking.Service;

import com.example.online_bus_booking.Repository.ChooseCampusRepository;
import org.springframework.stereotype.Service;

@Service
public class ChooseCampusService {
    private final ChooseCampusRepository chooseCampusRepository;

    public ChooseCampusService(ChooseCampusRepository chooseCampusRepository) {
        this.chooseCampusRepository = chooseCampusRepository;
    }

    public Object chooseCampus(String name) throws Exception {
        return chooseCampusRepository.chooseCampusByName(name);
    }
}
