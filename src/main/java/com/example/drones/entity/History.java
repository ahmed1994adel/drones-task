package com.example.drones.entity;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Data
@Entity
public class History {

    @Id
    @GeneratedValue
    private Integer id;

    private String serialNumber;

    private float battery;

}
