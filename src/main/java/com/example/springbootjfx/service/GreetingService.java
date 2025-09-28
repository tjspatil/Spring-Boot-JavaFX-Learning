package com.example.springbootjfx.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

/**
 * GreetingService - A Spring Service Bean with Configuration Properties
 * 
 * Key Learning Points:
 * 1. @Service annotation marks this as a Spring service component
 * 2. @Value annotation injects properties from application.properties
 * 3. Spring will automatically create and manage this bean
 * 4. This service can be injected into other components using @Autowired
 * 5. Services contain business logic and can be reused across the application
 */
@Service
public class GreetingService {

    // Inject configuration properties using @Value
    @Value("${greeting.default-message:Hello from Spring Boot!}")
    private String defaultMessage;
    
    @Value("${greeting.prefix:🌱 Spring says: }")
    private String greetingPrefix;

    /**
     * Create a personalized greeting message with time-based logic
     * 
     * @param name The name to greet
     * @return A formatted greeting string
     */
    public String createGreeting(String name) {
        if (name == null || name.trim().isEmpty()) {
            return greetingPrefix + "Hello, Anonymous User!";
        }
        
        // Business logic with time-based greetings
        String cleanName = name.trim();
        String timeGreeting = getTimeBasedGreeting();
        
        return String.format("%s%s, %s! Welcome to Spring Boot + JavaFX!", 
                           greetingPrefix, timeGreeting, cleanName);
    }

    /**
     * Get a default greeting message from configuration
     * 
     * @return Default greeting from application.properties
     */
    public String getDefaultGreeting() {
        return greetingPrefix + defaultMessage;
    }

    /**
     * Method that demonstrates more complex business logic
     * For example, this could call a database, web service, etc.
     * 
     * @param name The name to process
     * @return Information about the name
     */
    public String getNameInfo(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "No name provided";
        }
        
        String trimmedName = name.trim();
        return String.format("Name: '%s', Length: %d characters, Uppercase: %s", 
            trimmedName, trimmedName.length(), trimmedName.toUpperCase());
    }

    /**
     * Get greeting based on current time
     * 
     * @return Time-based greeting
     */
    private String getTimeBasedGreeting() {
        LocalTime now = LocalTime.now();
        int hour = now.getHour();
        
        if (hour < 12) {
            return "Good morning";
        } else if (hour < 17) {
            return "Good afternoon";
        } else {
            return "Good evening";
        }
    }

    /**
     * Get a motivational greeting for learning
     * 
     * @param name User's name
     * @return Motivational message
     */
    public String createLearningGreeting(String name) {
        String[] motivationalMessages = {
            "Keep learning and growing!",
            "You're doing great with Spring Boot!",
            "JavaFX + Spring Boot = Awesome!",
            "Dependency Injection is powerful!",
            "Keep exploring the Spring ecosystem!"
        };
        
        int index = Math.abs(name.hashCode()) % motivationalMessages.length;
        return greetingPrefix + motivationalMessages[index];
    }
}