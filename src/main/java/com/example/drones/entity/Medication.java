package com.example.drones.entity;

import javax.persistence.*;
import javax.validation.constraints.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
@Entity
public class Medication {


    @Id
    @GeneratedValue
    private Integer id;

    @NotNull(message = "name required")
    @Pattern(regexp = "^[a-zA-Z0-9_-]*$",message = "name contain only letters, numbers, -, _")
    private String name;

    @NotNull(message = "weight required")
    private double weight;

    @NotNull(message = "code required")
    @Pattern(regexp = "^[A-Z0-9_]*$",message = "code contain only upper case letters, numbers, _")
    private String code;

    @NotNull(message = "image path is required")
    private String image;

//- name (allowed only letters, numbers, ‘-‘, ‘_’);
//- weight;
//- code (allowed only upper case letters, underscore and numbers);
//- image (picture of the medication case).

    @ManyToOne
    @JoinColumn(name="drone_id", nullable=true)
    @JsonIgnore
    private Drone drone;

}
