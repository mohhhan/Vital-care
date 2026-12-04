package com.vitalcare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class VitalCareApplication {
    public static void main(String[] args) {
        SpringApplication.run(VitalCareApplication.class, args);
    }
}
