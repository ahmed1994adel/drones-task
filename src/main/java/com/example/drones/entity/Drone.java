package com.example.drones.entity;

import lombok.Data;

import javax.persistence.*;
import javax.validation.constraints.*;


@Data
@Entity
public class Drone{

    @Id
    @GeneratedValue
    private Integer id;

    @Size(max = 100,message = "Max is 100 char")
    private String serialNumber;

    private String model;

    @Max(value=500,message = "Max is 500gr")
    private double weight;

    private float battery;

    private String state;

//- serial number (100 characters max);
//- model (Lightweight, Middleweight, Cruiserweight, Heavyweight);
//- weight limit (500gr max);
//- battery capacity (percentage);
//- state (IDLE, LOADING, LOADED, DELIVERING, DELIVERED, RETURNING).

}
