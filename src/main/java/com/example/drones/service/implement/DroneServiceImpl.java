package com.example.drones.service.implement;

import com.example.drones.entity.Drone;
import com.example.drones.repository.DroneRepository;
import com.example.drones.repository.MedicationRepository;
import com.example.drones.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DroneServiceImpl implements DroneService {

    @Autowired
    DroneRepository droneRepository;

    @Override
    public Drone registerDrone(Drone drone) {
        return droneRepository.save(drone);
    }
}
