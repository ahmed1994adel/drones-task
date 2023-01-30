package com.example.drones.service;

import com.example.drones.dto.Response;
import com.example.drones.entity.Medication;

import java.util.List;

public interface MedicationService {

    Response loadMedicationItems(Integer droneId, Medication medication);
    List<Medication> droneMedications(Integer droneId);
}
