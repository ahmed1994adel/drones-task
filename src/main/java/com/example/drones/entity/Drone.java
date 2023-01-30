package com.example.drones.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.util.List;


@Data
@Entity
public class Drone{

    @Id
    @GeneratedValue
    private Integer id;

    @Size(max = 100,message = "Max is 100 char")
    @NotNull(message = "serial number required")
    private String serialNumber;

    @NotNull(message = "model required")
    @Pattern(regexp="^(Lightweight|Middleweight|Cruiserweight|Heavyweight)$",message="invalid model type")
    private String model;

    @Max(value=500,message = "Max is 500gr")
    @NotNull(message = "weight required")
    private double weight;

    @NotNull(message = "battery required")
    @Max(value=100,message = "Max is 100%")
    @Min(value=0,message = "Max is 0%")
    private float battery;

    @NotNull(message = "state required")
    @Pattern(regexp="^(IDLE|LOADING|LOADED|DELIVERING|DELIVERED|RETURNING)$",message="invalid state type")
    private String state;

//- serial number (100 characters max);
//- model (Lightweight, Middleweight, Cruiserweight, Heavyweight);
//- weight limit (500gr max);
//- battery capacity (percentage);
//- state (IDLE, LOADING, LOADED, DELIVERING, DELIVERED, RETURNING).

    @OneToMany(mappedBy="drone")
    @JsonIgnore
    private List<Medication> medications;
}




