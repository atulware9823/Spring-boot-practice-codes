package com.example.main;

import com.example.beans.Vehicle;
import com.example.cofig.ApplicationConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example2 {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        Vehicle veh = context.getBean("vehicle2",Vehicle.class);
        System.out.println("Method calling with spring bean for vehicle: "+ veh.getName());

    }
}
