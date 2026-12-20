package com.smartfarm.sensorservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SensorServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(SensorServiceApplication.class, args);
    }
}
