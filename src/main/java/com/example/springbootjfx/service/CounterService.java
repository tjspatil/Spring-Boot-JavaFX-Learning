package com.example.springbootjfx.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * CounterService - State Management with Configuration Properties
 * 
 * Key Learning Points:
 * 1. Spring services are singletons by default
 * 2. This means the same instance is shared across the entire application
 * 3. Be careful with mutable state in services!
 * 4. For thread safety, use synchronization if needed
 * 5. @Value can inject configuration properties for initial values and limits
 */
@Service
public class CounterService {

    // Inject configuration properties
    @Value("${counter.initial-value:0}")
    private int initialValue;
    
    @Value("${counter.max-value:100}")
    private int maxValue;
    
    @Value("${counter.min-value:-100}")
    private int minValue;

    private int currentValue;

    /**
     * Initialize the counter with configured initial value
     * Called after dependency injection is complete
     */
    public void initializeCounter() {
        if (currentValue == 0) { // Only initialize if not already set
            this.currentValue = initialValue;
        }
    }

    /**
     * Increment the counter with bounds checking
     * 
     * @return The new counter value
     */
    public synchronized int increment() {
        if (currentValue < maxValue) {
            currentValue++;
        }
        return currentValue;
    }

    /**
     * Decrement the counter with bounds checking
     * 
     * @return The new counter value
     */
    public synchronized int decrement() {
        if (currentValue > minValue) {
            currentValue--;
        }
        return currentValue;
    }

    /**
     * Reset the counter to configured initial value
     * 
     * @return The reset value
     */
    public synchronized int reset() {
        currentValue = initialValue;
        return currentValue;
    }

    /**
     * Get the current counter value without changing it
     * 
     * @return The current counter value
     */
    public synchronized int getCurrentValue() {
        return currentValue;
    }

    /**
     * Set the counter to a specific value
     * 
     * @param value The value to set
     * @return The new counter value
     */
    public synchronized int setValue(int value) {
        currentValue = value;
        return currentValue;
    }

    /**
     * Get a formatted string representation of the counter with limits
     * 
     * @return Formatted counter information
     */
    public String getCounterInfo() {
        return String.format("Counter: %d (Range: %d to %d)", 
                           getCurrentValue(), minValue, maxValue);
    }

    /**
     * Check if counter is at maximum value
     * 
     * @return true if at maximum
     */
    public boolean isAtMaximum() {
        return currentValue >= maxValue;
    }

    /**
     * Check if counter is at minimum value
     * 
     * @return true if at minimum
     */
    public boolean isAtMinimum() {
        return currentValue <= minValue;
    }

    /**
     * Get the configured limits
     * 
     * @return String describing the limits
     */
    public String getLimitsInfo() {
        return String.format("Min: %d, Max: %d, Initial: %d", 
                           minValue, maxValue, initialValue);
    }
}