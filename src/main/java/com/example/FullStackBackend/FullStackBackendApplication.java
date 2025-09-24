package com.example.FullStackBackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// <-- Add scanBasePackages here
@SpringBootApplication(scanBasePackages = "com.example.FullStackBackend")
public class FullStackBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FullStackBackendApplication.class, args);
    }
}
