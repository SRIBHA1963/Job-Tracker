package com.example.jobtracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * This is the Spring Boot entry point.
 * @SpringBootApplication tells Spring:
 * - scan this package and subpackages for components (controllers, services, etc)
 * - auto configure web server (Tomcat)
 */
@SpringBootApplication
public class JobTrackerApplication {

    public static void main(String[] args) {
        // Starts the Spring Boot app. Launches embedded HTTP server on port 8080.
        SpringApplication.run(JobTrackerApplication.class, args);
    }
}
