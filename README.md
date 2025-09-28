# Spring Boot + JavaFX Learning Guide

This project will teach you Spring Boot with JavaFX implementation from scratch.

## What You'll Learn

### 1. **Spring Boot Fundamentals**
- What is Spring Boot and why use it?
- Dependency Injection and Inversion of Control (IoC)
- Spring Boot Auto-configuration
- Application Properties and Configuration
- Spring Boot Starters

### 2. **JavaFX Fundamentals**
- What is JavaFX?
- JavaFX Application Lifecycle
- FXML vs Programmatic UI creation
- Scene Graph and Nodes
- Controllers and Event Handling

### 3. **Integration Concepts**
- How to integrate Spring Boot with JavaFX
- Managing JavaFX controllers with Spring
- Dependency injection in JavaFX controllers
- Application context and bean management

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── example/
│   │           └── springbootjfx/
│   │               ├── SpringBootJfxApplication.java     # Main Spring Boot Application
│   │               ├── JavaFxApplication.java           # JavaFX Application Class
│   │               ├── config/                          # Configuration classes
│   │               ├── controller/                      # JavaFX Controllers
│   │               ├── service/                         # Business Logic Services
│   │               ├── model/                          # Data Models
│   │               └── util/                           # Utility classes
│   └── resources/
│       ├── fxml/                                       # FXML files
│       ├── css/                                        # Stylesheets
│       ├── images/                                     # Images and icons
│       └── application.properties                      # Spring Boot properties
└── test/                                              # Test files
```

## Learning Path

1. **Setup and Basic Configuration** - Start with basic Spring Boot setup
2. **Simple JavaFX Window** - Create your first JavaFX window
3. **Spring Integration** - Connect Spring Boot with JavaFX
4. **FXML and Controllers** - Learn FXML-based UI development
5. **Services and Dependency Injection** - Implement business logic
6. **Data Binding and Events** - Handle user interactions
7. **Advanced Features** - CSS styling, multiple windows, etc.

## Prerequisites

- Java 11 or higher
- Basic understanding of Java programming
- Maven or Gradle (we'll use Maven)

Let's start building!