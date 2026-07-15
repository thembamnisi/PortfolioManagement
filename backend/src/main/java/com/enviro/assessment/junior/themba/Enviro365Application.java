package com.enviro.assessment.junior.themba;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Enviro365 Spring Boot Application
 * Main application entry point for the Investment Withdrawal Management System
 * 
 * Features:
 * - RESTful API for investor, portfolio, and withdrawal management
 * - Comprehensive business rule validation
 * - Centralized exception handling
 * - Database persistence with JPA
 * 
 * Packages:
 * - controllers: REST API endpoints
 * - services: Business logic layer
 * - repositories: Data access layer
 * - entities: JPA persistent entities
 * - dtos: Data Transfer Objects
 * - mapper: Entity to DTO mapping
 * - exceptions: Custom exceptions
 * 
 * AI Usage: Application structure generated with AI assistance
 * Customization: Spring Boot configuration implemented manually
 */
@SpringBootApplication
public class Enviro365Application {

    public static void main(String[] args) {
        SpringApplication.run(Enviro365Application.class, args);
    }
}
