package com.enviro.assessment.junior.themba.exception;

/**
 * Custom Exception for Resource Not Found scenarios
 * Used when attempting to retrieve entities that do not exist
 * 
 * AI Usage: Exception class structure generated with AI assistance
 * Business logic: Thrown when resource lookup fails
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * Constructor with error message
     * @param message - descriptive error message
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    /**
     * Constructor with error message and cause
     * @param message - descriptive error message
     * @param cause - the cause of the exception
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
