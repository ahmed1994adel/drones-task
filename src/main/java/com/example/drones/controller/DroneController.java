package com.example.drones.controller;

import com.example.drones.dto.Response;
import com.example.drones.entity.Drone;
import com.example.drones.service.DroneService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping(path = {"api/v1/register"})
@Tag(name = "Register", description = "Register API's")
public class DroneController {

    @Autowired
    DroneService registerService;

    @Operation(summary = "Register Drone", description = "", tags = { "Register" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/drone", method = RequestMethod.POST)
    private ResponseEntity<Response<Drone>> test(@Valid @RequestBody Drone drone) {


        Drone output = new Drone();
        output = registerService.registerDrone(drone);

        Response response = new Response<>();
        response = new Response("success",HttpStatus.CREATED.value(),output);
        return ResponseEntity.status(response.getStatus_code()).body(response);
    }
}
