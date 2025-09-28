package com.example.springbootjfx.controller;

import com.example.springbootjfx.service.CounterService;
import com.example.springbootjfx.service.GreetingService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * MainController - JavaFX Controller with Spring Dependency Injection
 * 
 * Key Learning Points:
 * 1. @Controller - Spring annotation to mark this as a controller component
 * 2. @Autowired - Spring's dependency injection mechanism
 * 3. @FXML - JavaFX annotation to inject FXML elements
 * 4. Initializable - JavaFX interface for controller initialization
 */
@Controller
public class MainController implements Initializable {

    // === Spring Services (Dependency Injection) ===
    @Autowired
    private GreetingService greetingService;
    
    @Autowired
    private CounterService counterService;

    // === FXML Elements (Injected from FXML file) ===
    @FXML
    private Label titleLabel;
    
    @FXML
    private TextField nameInput;
    
    @FXML
    private Button greetButton;
    
    @FXML
    private Label greetingLabel;
    
    @FXML
    private Label counterLabel;
    
    @FXML
    private Button incrementButton;
    
    @FXML
    private Button decrementButton;
    
    @FXML
    private Button resetButton;

    /**
     * JavaFX Controller Initialization
     * Called automatically after FXML loading
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("MainController initialized!");
        
        // Initialize the counter display
        updateCounterDisplay();
        
        // Set initial greeting
        greetingLabel.setText("Enter your name and click 'Say Hello'");
    }

    // === Event Handlers ===
    
    /**
     * Handle greeting button click
     * Demonstrates Spring service usage
     */
    @FXML
    private void handleGreeting() {
        String name = nameInput.getText().trim();
        
        if (name.isEmpty()) {
            greetingLabel.setText("Please enter your name!");
            return;
        }
        
        // Use Spring service to generate greeting
        String greeting = greetingService.createGreeting(name);
        greetingLabel.setText(greeting);
        
        // Clear input field
        nameInput.clear();
    }

    /**
     * Handle increment button click
     */
    @FXML
    private void handleIncrement() {
        counterService.increment();
        updateCounterDisplay();
        System.out.println("Counter incremented to: " + counterService.getCurrentValue());
    }

    /**
     * Handle decrement button click
     */
    @FXML
    private void handleDecrement() {
        counterService.decrement();
        updateCounterDisplay();
        System.out.println("Counter decremented to: " + counterService.getCurrentValue());
    }

    /**
     * Handle reset button click
     */
    @FXML
    private void handleReset() {
        counterService.reset();
        updateCounterDisplay();
        System.out.println("Counter reset to: " + counterService.getCurrentValue());
    }

    /**
     * Update the counter display
     * Private helper method
     */
    private void updateCounterDisplay() {
        int currentValue = counterService.getCurrentValue();
        counterLabel.setText("Count: " + currentValue);
        
        // Example of dynamic styling based on value
        if (currentValue > 0) {
            counterLabel.getStyleClass().removeAll("negative", "zero");
            counterLabel.getStyleClass().add("positive");
        } else if (currentValue < 0) {
            counterLabel.getStyleClass().removeAll("positive", "zero");
            counterLabel.getStyleClass().add("negative");
        } else {
            counterLabel.getStyleClass().removeAll("positive", "negative");
            counterLabel.getStyleClass().add("zero");
        }
    }

    // === Getter methods (for testing purposes) ===
    
    public String getGreetingText() {
        return greetingLabel.getText();
    }
    
    public String getCounterText() {
        return counterLabel.getText();
    }
}