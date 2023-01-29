package com.example.drones.controller;

import com.example.drones.entity.Drone;
import com.example.drones.entity.Medication;
import com.example.drones.repository.DroneRepository;
import com.example.drones.repository.MedicationRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * author by @Ahmed Adel
 */
@Slf4j
@RestController
@RequestMapping(path = {"api/v1/dispatch"})
@Tag(name = "Dispatch", description = "Config API's")
public class DispatchController {

    @Autowired
    DroneRepository droneRepository;

    @Autowired
    MedicationRepository medicationRepository;

    @Operation(summary = "The specific communicaiton with the drone", description = "", tags = { "Dispatch" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/test", method = RequestMethod.POST)
    private ResponseEntity<Drone> test(@Valid @RequestBody Drone drone) {
        Drone output = new Drone();
        try {
            output = droneRepository.save(drone);
        }
        catch (Exception ex){
            log.error("ex: "+ex);
        }
        return ResponseEntity.status(HttpStatus.OK).body(output);
    }

    @Operation(summary = "The specific communicaiton with the drone", description = "", tags = { "Dispatch" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/test1", method = RequestMethod.POST)
    private ResponseEntity<Medication> test1(@Valid @RequestBody Medication medication) {

        Drone drone = droneRepository.findById(5).get();
        //log.info(drone.getId()+"");
        Medication output = new Medication();
        try {
            medication.setDrone(drone);
            output = medicationRepository.save(medication);
        }
        catch (Exception ex){
            log.error("ex: "+ex);
        }
        return ResponseEntity.status(HttpStatus.OK).body(output);
    }

    @Operation(summary = "The specific communicaiton with the drone", description = "", tags = { "Dispatch" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/list", method = RequestMethod.POST)
    private ResponseEntity<List<Medication>> list(@Valid @RequestBody Medication medication) {

        //Drone drone = droneRepository.findById(5).get();
        //log.info(drone.getId()+"");
        List<Medication> output = new ArrayList<>();
        try {
            //medication.setDrone(drone);
            output = medicationRepository.findAll();
        }
        catch (Exception ex){
            log.error("ex: "+ex);
        }
        return ResponseEntity.status(HttpStatus.OK).body(output);
    }

    @Operation(summary = "The specific communicaiton with the drone", description = "", tags = { "Dispatch" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/list1", method = RequestMethod.POST)
    private ResponseEntity<List<Drone>> list1(@Valid @RequestBody Drone drone) {

        //Drone drone = droneRepository.findById(5).get();
        //log.info(drone.getId()+"");
        List<Drone> output = new ArrayList<>();
        try {
            //medication.setDrone(drone);
            output = droneRepository.findAll();
//            for (Drone drone1:output){
//                log.info(drone1.getId()+"d: "+drone1.getMedications().size());
//            }
        }
        catch (Exception ex){
            log.error("ex: "+ex);
        }
        return ResponseEntity.status(HttpStatus.OK).body(output);
    }
}
