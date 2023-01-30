package com.example.drones.dto;

import lombok.Data;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class Response<T> {

    private String message;
    private int status_code = 0;
    private LocalDateTime serverTime;
    private T body;

    public Response() {}

    public Response(String message, int status_code, T body) {

        this.message = message;
        this.status_code = status_code;
        this.body = body;
        this.serverTime = LocalDateTime.now();
    }

}
