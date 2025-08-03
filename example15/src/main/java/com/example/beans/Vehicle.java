package com.example.beans;

import org.springframework.stereotype.Component;

@Component("vehicleBean")
public class Vehicle {
    private String name="Honda";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
