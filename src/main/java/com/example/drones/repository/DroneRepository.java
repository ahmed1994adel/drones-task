package com.example.drones.repository;

import com.example.drones.dto.AvailableDrones;
import com.example.drones.entity.Drone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public interface DroneRepository extends JpaRepository<Drone,Integer> {


    @Query(value = "select d as drone,sum(m.weight) as sum from Drone d" +
            " left join Medication m on d.id = m.drone.id " +
            " where (d.state = 'IDLE' or d.state ='LOADING' or d.state = 'RETURNING')" +
            //" and sum(m.weight) > 100  " +
            " group by d.id")
    List<AvailableDrones> availableDrones();

}
