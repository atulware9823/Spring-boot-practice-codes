package com.example.main;

import com.example.config.ProjectConfig;
import com.example.services.VehicleServices;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example16 {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        VehicleServices vehicleServices1 = context.getBean(VehicleServices.class);
        VehicleServices vehicleServices2 = context.getBean("vehicleServices",VehicleServices.class);
        System.out.println("Hashcode of vehicleServices1: " + vehicleServices1.hashCode());
        System.out.println("Hashcode of vehicleServices2: " + vehicleServices2.hashCode());
        if(vehicleServices1.hashCode()==vehicleServices2.hashCode()){
            System.out.println("Example of Singleton bean");
        }else {
            System.out.println("Example of Prototype bean");
        }
    }
}
