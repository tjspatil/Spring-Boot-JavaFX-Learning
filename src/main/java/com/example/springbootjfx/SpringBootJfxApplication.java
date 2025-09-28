package com.example.springbootjfx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import javafx.application.Application;

/**
 * LESSON 1: Spring Boot Application Class
 * 
 * This is the main entry point of our Spring Boot application.
 * Let's break down what each annotation and method does:
 * 
 * @SpringBootApplication: This is a convenience annotation that combines:
 * - @Configuration: Allows this class to define Spring beans
 * - @EnableAutoConfiguration: Enables Spring Boot's auto-configuration
 * - @ComponentScan: Enables component scanning in this package and sub-packages
 */
@SpringBootApplication
public class SpringBootJfxApplication {

    /**
     * The Spring Application Context - this holds all the Spring beans
     * We make it static so JavaFX can access it
     */
    private static ConfigurableApplicationContext applicationContext;

    /**
     * Main method - the entry point of our application
     * 
     * KEY CONCEPT: We don't directly start JavaFX here!
     * Instead, we:
     * 1. Start Spring Boot context first
     * 2. Then launch JavaFX application
     * 
     * This ensures Spring is fully initialized before JavaFX starts
     */
    public static void main(String[] args) {
        // Disable JavaFX implicit exit
        // This prevents JavaFX from shutting down when the last window closes
        System.setProperty("javafx.preloader", "false");
        
        // Start Spring Boot application context
        applicationContext = SpringApplication.run(SpringBootJfxApplication.class, args);
        
        // Launch JavaFX application
        Application.launch(JavaFxApplication.class, args);
    }

    /**
     * Getter for the Spring application context
     * This allows JavaFX controllers to access Spring beans
     */
    public static ConfigurableApplicationContext getApplicationContext() {
        return applicationContext;
    }

    /**
     * Method to shutdown both Spring and JavaFX properly
     */
    public static void shutdown() {
        if (applicationContext != null) {
            SpringApplication.exit(applicationContext);
        }
        System.exit(0);
    }
}