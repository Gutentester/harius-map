package com.hariusi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HariusiMapApplication {
    public static void main(String[] args) {
        SpringApplication.run(HariusiMapApplication.class, args);
    }
}