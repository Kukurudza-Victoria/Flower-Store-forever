package ua.edu.ucu.apps;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class FlowerStoreContinApplication {

    public static void main(String[] args) {
       TimeZone.setDefault(TimeZone.getTimeZone("Europe/Kyiv"));
       SpringApplication.run(FlowerStoreContinApplication.class, args);
    }

}

