package com.example.springbootjfx;

import com.example.springbootjfx.config.JavaFxConfig;
import com.example.springbootjfx.service.CounterService;
import org.springframework.context.ConfigurableApplicationContext;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX Application Class with Enhanced Spring Integration
 * 
 * Key Learning Points:
 * 1. JavaFX Application has a specific lifecycle: init() -> start() -> stop()
 * 2. We integrate with Spring by getting controllers from the Spring context
 * 3. The start() method is called on the JavaFX Application Thread
 * 4. Configuration properties can be injected for window settings
 * 5. Services can be initialized during application startup
 */
public class JavaFxApplication extends Application {

    private ConfigurableApplicationContext applicationContext;
    private String windowTitle;
    private int windowWidth;
    private int windowHeight;
    private boolean windowResizable;

    /**
     * init() method is called before start()
     * This is where we can do initialization that doesn't involve the JavaFX scene graph
     */
    @Override
    public void init() {
        // Get the Spring application context
        applicationContext = SpringBootJfxApplication.getApplicationContext();
        
        // Load configuration properties
        loadConfiguration();
        
        // Initialize services
        initializeServices();
    }
    
    /**
     * Load configuration from Spring properties
     */
    private void loadConfiguration() {
        if (applicationContext != null) {
            // Get configuration values from Spring environment
            var environment = applicationContext.getEnvironment();
            windowTitle = environment.getProperty("javafx.title", "Spring Boot + JavaFX Learning App");
            windowWidth = environment.getProperty("javafx.width", Integer.class, 600);
            windowHeight = environment.getProperty("javafx.height", Integer.class, 500);
            windowResizable = environment.getProperty("javafx.resizable", Boolean.class, true);
        }
    }
    
    /**
     * Initialize Spring services
     */
    private void initializeServices() {
        if (applicationContext != null) {
            // Initialize the counter service with configured initial value
            CounterService counterService = applicationContext.getBean(CounterService.class);
            counterService.initializeCounter();
            
            System.out.println("✅ Services initialized successfully!");
            System.out.println("   Counter Service: " + counterService.getLimitsInfo());
        }
    }

    /**
     * start() method is the main JavaFX method
     * This is where we create and show our primary stage (main window)
     * 
     * @param primaryStage - The main window provided by JavaFX
     */
    @Override
    public void start(Stage primaryStage) {
        try {
            // Use our Spring-aware FXML loader
            JavaFxConfig.SpringFxmlLoader fxmlLoader = applicationContext.getBean(JavaFxConfig.SpringFxmlLoader.class);
            
            // Load the FXML file with Spring integration
            Parent root = fxmlLoader.load("/fxml/main.fxml");
            
            // Create a scene with the loaded FXML using configured dimensions
            Scene scene = new Scene(root, windowWidth, windowHeight);
            
            // Add CSS styling
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            // Configure the primary stage with properties
            primaryStage.setTitle(windowTitle);
            primaryStage.setScene(scene);
            primaryStage.setResizable(windowResizable);
            primaryStage.setMinWidth(400);
            primaryStage.setMinHeight(350);
            
            // Handle window close event
            primaryStage.setOnCloseRequest(event -> {
                System.out.println("🚪 Application closing...");
                // Shutdown Spring Boot application when window is closed
                SpringBootJfxApplication.shutdown();
            });
            
            // Show the stage
            primaryStage.show();
            
            System.out.println("🎉 JavaFX Application started successfully!");
            System.out.println("   Window: " + windowTitle);
            System.out.println("   Size: " + windowWidth + "x" + windowHeight);
            
        } catch (Exception e) {
            System.err.println("❌ Error starting JavaFX application: " + e.getMessage());
            e.printStackTrace();
            // If something goes wrong, shutdown gracefully
            SpringBootJfxApplication.shutdown();
        }
    }

    /**
     * stop() method is called when the application is shutting down
     * This is where we can clean up resources
     */
    @Override
    public void stop() {
        // Shutdown Spring Boot application context
        if (applicationContext != null) {
            SpringBootJfxApplication.shutdown();
        }
        // Exit the platform
        Platform.exit();
    }
}