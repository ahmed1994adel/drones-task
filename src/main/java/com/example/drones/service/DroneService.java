package com.example.drones.service;

import com.example.drones.dto.Response;
import com.example.drones.entity.Drone;

import java.util.List;

public interface DroneService {

    Response registerDrone(Drone drone);
    List<Drone> availableDrones();
    Response getDrone(Integer droneId);
}
