package com.example.cofig;

import com.example.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    Vehicle vehicle(){
        var veh = new Vehicle();
        veh.setName("BMW");
        return veh;
    }

    @Bean
    String hello(){
        return "Hello";
    }

    @Bean
    Integer num(){
        return 5;
    }
}
