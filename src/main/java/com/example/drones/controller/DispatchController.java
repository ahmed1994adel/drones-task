package com.example.drones.controller;

import com.example.drones.entity.Drone;
import com.example.drones.repository.DroneRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @Operation(summary = "The specific communicaiton with the drone", description = "", tags = { "Dispatch" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/test", method = RequestMethod.POST)
    private ResponseEntity<Drone> test(@RequestBody Drone drone) {

        drone = droneRepository.save(drone);
        return ResponseEntity.status(HttpStatus.OK).body(drone);
    }
}
