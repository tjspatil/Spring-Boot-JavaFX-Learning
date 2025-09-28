package com.example.springbootjfx.config;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.io.IOException;
import java.net.URL;

/**
 * SpringFxmlLoader Configuration
 * 
 * Key Learning Points:
 * 1. @Configuration - Marks this as a Spring configuration class
 * 2. @Bean - Creates Spring-managed beans
 * 3. @Scope("prototype") - Creates new instance for each injection
 * 4. ApplicationContext - Spring's IoC container
 * 
 * This class enables Spring dependency injection in JavaFX controllers
 */
@Configuration
public class JavaFxConfig {

    @Autowired
    private ApplicationContext applicationContext;

    /**
     * Creates a Spring-aware FXML loader
     * 
     * This bean allows JavaFX controllers to be managed by Spring,
     * enabling dependency injection with @Autowired
     */
    @Bean
    @Scope("prototype")
    public SpringFxmlLoader springFxmlLoader() {
        return new SpringFxmlLoader();
    }

    /**
     * Custom FXML Loader that integrates with Spring
     * 
     * This inner class demonstrates how to bridge JavaFX and Spring frameworks
     */
    public class SpringFxmlLoader {
        
        /**
         * Load FXML file with Spring-managed controller
         * 
         * @param fxmlPath Path to FXML file (e.g., "/fxml/main.fxml")
         * @return Loaded Parent node
         * @throws IOException if FXML file cannot be loaded
         */
        public Parent load(String fxmlPath) throws IOException {
            FXMLLoader loader = new FXMLLoader();
            
            // Set the location of the FXML file
            URL fxmlUrl = getClass().getResource(fxmlPath);
            if (fxmlUrl == null) {
                throw new IOException("Cannot find FXML file: " + fxmlPath);
            }
            loader.setLocation(fxmlUrl);
            
            // Set controller factory to use Spring's ApplicationContext
            // This enables @Autowired dependency injection in controllers
            loader.setControllerFactory(applicationContext::getBean);
            
            // Load and return the FXML
            return loader.load();
        }
        
        /**
         * Load FXML and get both Parent and Controller
         * 
         * @param fxmlPath Path to FXML file
         * @return FxmlLoadResult containing both parent and controller
         * @throws IOException if FXML file cannot be loaded
         */
        public <T> FxmlLoadResult<T> loadWithController(String fxmlPath) throws IOException {
            FXMLLoader loader = new FXMLLoader();
            
            URL fxmlUrl = getClass().getResource(fxmlPath);
            if (fxmlUrl == null) {
                throw new IOException("Cannot find FXML file: " + fxmlPath);
            }
            loader.setLocation(fxmlUrl);
            loader.setControllerFactory(applicationContext::getBean);
            
            Parent parent = loader.load();
            T controller = loader.getController();
            
            return new FxmlLoadResult<>(parent, controller);
        }
    }

    /**
     * Result container for FXML loading with controller access
     */
    public static class FxmlLoadResult<T> {
        private final Parent parent;
        private final T controller;

        public FxmlLoadResult(Parent parent, T controller) {
            this.parent = parent;
            this.controller = controller;
        }

        public Parent getParent() {
            return parent;
        }

        public T getController() {
            return controller;
        }
    }
}