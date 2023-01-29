package com.example.drones.repository;

import com.example.drones.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface MedicationRepository extends JpaRepository<Medication,Integer> {



}
