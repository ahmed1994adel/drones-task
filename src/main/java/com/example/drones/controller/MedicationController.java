package com.example.drones.controller;

import com.example.drones.dto.Response;
import com.example.drones.entity.Drone;
import com.example.drones.entity.Medication;
import com.example.drones.repository.DroneRepository;
import com.example.drones.repository.MedicationRepository;
import com.example.drones.service.MedicationService;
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
@RequestMapping(path = {"api/v1/medication"})
@Tag(name = "Medication", description = "Medication API's")
public class MedicationController {

    @Autowired
    MedicationService medicationService;


    @Operation(summary = "Config medication with the drone", description = "", tags = { "Medication" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/load/{droneId}", method = RequestMethod.POST)
    private ResponseEntity<Response<Medication>> load(@Valid @RequestBody Medication medication,
                                                      @PathVariable Integer droneId) {
        Response response = new Response<>();
        response = medicationService.loadMedicationItems(droneId,medication);

        if(response.getStatus_code() == 201){
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
        else {
            return ResponseEntity.status(response.getStatus_code()).body(response);
        }

    }

    @Operation(summary = "List medication of drone", description = "", tags = { "Medication" })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success"),
            @ApiResponse(responseCode = "500", description = "Error in saving")
    })
    @RequestMapping(value = "/list/{droneId}", method = RequestMethod.GET)
    private ResponseEntity<Response<List<Medication>>> list(@PathVariable Integer droneId) {

        List<Medication> medications = medicationService.droneMedications(droneId);

        Response response = new Response<>();
        response = new Response("success",HttpStatus.OK.value(),medications);
        return ResponseEntity.status(response.getStatus_code()).body(response);

    }

}
