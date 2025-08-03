package com.example.services;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component(value = "vehicleServices")
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
public class VehicleServices {
    public VehicleServices() {
        System.out.println("vehicleService bean initialization");
    }
}
