package com.example.implementations;

import com.example.interfaces.Speakers;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class SonySpeakers implements Speakers {
    @Override
    public String makeSound() {
        return "Music player from Sony Speakers";
    }
}
