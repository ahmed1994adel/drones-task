package com.example.drones.service.implement;

import com.example.drones.dto.AvailableDrones;
import com.example.drones.dto.Response;
import com.example.drones.entity.Drone;
import com.example.drones.entity.Medication;
import com.example.drones.repository.DroneRepository;
import com.example.drones.service.DroneService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class DroneServiceImpl implements DroneService {

    @Autowired
    DroneRepository droneRepository;

    @Override
    public Response registerDrone(Drone drone) {
        Response response = new Response<>();
        if(drone.getState().equals("LOADING")){
            if(drone.getBattery() < 25){
                response = new Response("drone battery low than 25 when state is LOADING",400,null);
                return response;
            }
        }
        Drone output = droneRepository.save(drone);
        response = new Response("sussess",201,output);
        return response;
    }

    @Override
    public List<Drone> availableDrones() {

        List<Drone> drones = new ArrayList<>();

        List<AvailableDrones> dronesList = droneRepository.availableDrones();
        for (AvailableDrones availableDrones:dronesList){
            if(availableDrones.getSum() != null){
                if(availableDrones.getSum() < availableDrones.getDrone().getWeight() ){
                    drones.add(availableDrones.getDrone());
                }
            }
            else {
                drones.add(availableDrones.getDrone());
            }
        }

        return drones;
    }

    @Override
    public Response getDrone(Integer droneId) {

        Response response = new Response<>();

        Drone output = new Drone();
        Optional<Drone> drone = droneRepository.findById(droneId);
        if(drone.isPresent())
        {
            output = drone.get();
            response = new Response("success",200,output);
            return response;

        }
        response = new Response("drone not found",404,null);
        return response;
    }
}
