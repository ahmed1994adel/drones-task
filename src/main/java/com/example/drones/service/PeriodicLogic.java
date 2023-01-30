package com.example.drones.service;

import com.example.drones.entity.Drone;
import com.example.drones.entity.History;
import com.example.drones.repository.DroneRepository;
import com.example.drones.repository.HistoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Configuration
@EnableScheduling
@Slf4j
public class PeriodicLogic {


    @Autowired
    DroneRepository droneRepository;

    @Autowired
    HistoryRepository historyRepository;

    @Scheduled(cron = "*/30 * * * * *")
    public void cancel() {

        List<Drone> droneList = droneRepository.findAll();

        for(Drone drone:droneList){

            History history = new History();
            history.setSerialNumber(drone.getSerialNumber());
            history.setBattery(drone.getBattery());

            historyRepository.saveAndFlush(history);

            log.info(LocalDateTime.now()+" >> Drone: "+drone.getSerialNumber() +" battery level is: "+drone.getBattery());
        }
    }
}
