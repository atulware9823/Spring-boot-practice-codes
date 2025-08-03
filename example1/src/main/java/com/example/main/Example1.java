package com.example.main;

import com.example.beans.Vehicle;
import com.example.cofig.ApplicationConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example1 {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        vehicle.setName("AUDI");
        System.out.println("Method calling without spring bean for vehicle: "+ vehicle.getName());

        var context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        Vehicle veh = context.getBean(Vehicle.class);
        System.out.println("Method calling with spring bean for vehicle: "+ veh.getName());

        String hello = context.getBean(String.class);
        System.out.println("Printing hello bean: " + hello);

        Integer num = context.getBean(Integer.class);
        System.out.println("Printing number from bean: " + num);
    }
}
