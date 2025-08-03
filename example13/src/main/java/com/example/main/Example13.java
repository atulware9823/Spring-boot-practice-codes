package com.example.main;

import com.example.beans.Person;
import com.example.beans.Vehicle;
import com.example.config.Config;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Example13 {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(Config.class);
        Person person = context.getBean(Person.class);
//        String[] persons = context.getBeanNamesForType(Person.class);
//        String[] names = context.getBeanNamesForType(Vehicle.class);
        person.getVehicle().getVehicleServices().playMusic();
        person.getVehicle().getVehicleServices().moveVehicle();
    }
}
