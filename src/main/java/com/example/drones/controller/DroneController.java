package com.example.drones.controller;

import com.example.drones.dto.Response;
import com.example.drones.entity.Drone;
import com.example.drones.entity.Medication;
import com.example.drones.service.DroneService;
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
import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = {"api/v1/drone"})
@Tag(name = "Drone", description = "Drone API's")
public class DroneController {

    @Autowired
    DroneService droneService;

    @Operation(summary = "Register Drone", description = "", tags = { "Drone" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    private ResponseEntity<Response<Drone>> register(@Valid @RequestBody Drone drone) {

        Response response = new Response<>();
        response = droneService.registerDrone(drone);

        if(response.getStatus_code() == 201){
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
        else {
            return ResponseEntity.status(response.getStatus_code()).body(response);
        }
    }


    @Operation(summary = "Available drones for loading", description = "", tags = { "Drone" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    private ResponseEntity<Response<List<Drone>>> list() {

        List<Drone> drones = droneService.availableDrones();

        Response response = new Response<>();
        response = new Response("success",HttpStatus.OK.value(),drones);
        return ResponseEntity.status(response.getStatus_code()).body(response);
    }

    @Operation(summary = "drone battery level", description = "", tags = { "Drone" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/{droneId}", method = RequestMethod.GET)
    private ResponseEntity<Response<Drone>> list(@PathVariable Integer droneId) {


        Response response = new Response<>();
        response = droneService.getDrone(droneId);

        if(response.getStatus_code() == 200){
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        else {
            return ResponseEntity.status(response.getStatus_code()).body(response);
        }

    }
}
