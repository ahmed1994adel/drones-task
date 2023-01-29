package com.example.drones.entity;

import javax.persistence.*;
import javax.validation.constraints.*;
import lombok.Data;

@Data
@Entity
public class Medication {


    @Id
    @GeneratedValue
    private Integer id;

    @Pattern(regexp = "^[a-zA-Z0-9_-]*$",message = "name contain only letters, numbers, -, _")
    private String name;

    private double weight;

    @Pattern(regexp = "^[A-Z0-9_]*$",message = "name contain only upper case letters, numbers, _")
    private String code;

    private String image;

//- name (allowed only letters, numbers, ‘-‘, ‘_’);
//- weight;
//- code (allowed only upper case letters, underscore and numbers);
//- image (picture of the medication case).

}
