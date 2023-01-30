package com.example.drones;

import com.example.drones.entity.Drone;
import com.example.drones.entity.Medication;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc //need this in Spring Boot test
public class APIControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    public void availableDrones() throws Exception {
        String uri = "http://localhost:2030/api/v1/drone/list";

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri)).andReturn();
        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);
    }

    @Test
    public void droneBattery() throws Exception {
        String uri = "http://localhost:2030/api/v1/drone/62";

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri)).andReturn();
        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);
    }

    @Test
    public void medicationListOfDrone() throws Exception {
        String uri = "http://localhost:2030/api/v1/medication/list/62";

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri)).andReturn();
        int status = mvcResult.getResponse().getStatus();

        assertEquals(200, status);
    }

    @Test
    public void addDrone() throws Exception {

        String uri = "http://localhost:2030/api/v1/drone/register";

        Drone drone = new Drone();

        drone.setBattery(10);
        drone.setModel("Lightweight");
        drone.setState("IDLE");
        drone.setWeight(499);
        drone.setSerialNumber("xx_ww-10");

        ObjectMapper objectMapper = new ObjectMapper();
        String x=  objectMapper.writeValueAsString(drone);

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(x)).andReturn();

        int status = mvcResult.getResponse().getStatus();

        assertEquals(201, status);

    }

    @Test
    public void loadMedication() throws Exception {

        String uri = "http://localhost:2030/api/v1/medication/load/62";

        Medication medication = new Medication();

        medication.setCode("12_FT");
        medication.setImage("/images/photo.jpg");
        medication.setName("ID_10-id");
        medication.setWeight(1);

        ObjectMapper objectMapper = new ObjectMapper();
        String x=  objectMapper.writeValueAsString(medication);

        MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(x)).andReturn();

        int status = mvcResult.getResponse().getStatus();

        assertEquals(201, status);

    }


}