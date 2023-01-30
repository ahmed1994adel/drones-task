package com.example.drones.service.implement;

import com.example.drones.dto.Response;
import com.example.drones.entity.Drone;
import com.example.drones.entity.Medication;
import com.example.drones.repository.DroneRepository;
import com.example.drones.repository.MedicationRepository;
import com.example.drones.service.MedicationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class MedicationServiceImpl implements MedicationService {


    @Autowired
    MedicationRepository medicationRepository;

    @Autowired
    DroneRepository droneRepository;

    @Override
    public Response loadMedicationItems(Integer droneId, Medication medication) {

        Response response = new Response<>();

        Optional<Drone> drone = droneRepository.findById(droneId);
        if(drone.isPresent())
        {

            if(drone.get().getMedications() != null && drone.get().getMedications().size() > 1){
                double droneItemsWeight = 0;

                for(Medication med:drone.get().getMedications()){
                    droneItemsWeight +=med.getWeight();
                }

                if( (droneItemsWeight+medication.getWeight() > drone.get().getWeight() )
                        || (droneItemsWeight+medication.getWeight() > 500) ){
                    response = new Response("item of medication weight will exceed drone weight " +drone.get().getWeight(),400,null);
                    return response;
                }
                else {
                    medication.setDrone(drone.get());
                    Medication output =medicationRepository.save(medication);
                    response = new Response("sussess",201,output);
                    return response;
                }
            }
            else {

                if( medication.getWeight() > 500 ){
                    response = new Response("item of medication weight will exceed 500gr",400,null);
                    return response;
                }
                else {
                    medication.setDrone(drone.get());
                    Medication output =medicationRepository.save(medication);
                    response = new Response("sussess",201,output);
                    return response;
                }

            }


        }
        response = new Response("drone not found",404,null);
        return response;
    }

    @Override
    public List<Medication> droneMedications(Integer droneId) {
        List<Medication> medications = new ArrayList<>();
        Optional<Drone> drone = droneRepository.findById(droneId);
        if(drone.isPresent())
        {
            log.info(drone.get().getMedications().size()+"    ss");
            medications = drone.get().getMedications();
        }

        return medications;
    }
}
