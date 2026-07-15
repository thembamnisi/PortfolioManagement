package com.enviro.assessment.junior.themba.exception;

/**
 * Custom Exception for Invalid Withdrawal scenarios
 * Used when withdrawal validation rules are violated
 * 
 * Business Rules Validated:
 * 1. Age > 65 for retirement withdrawals
 * 2. Withdrawal amount does not exceed current balance
 * 3. Withdrawal amount does not exceed 90% of current balance
 * 
 * AI Usage: Exception class structure generated with AI assistance
 * Business logic: Thrown when business rules are violated
 */
public class InvalidWithdrawalException extends RuntimeException {
    
    /**
     * Constructor with error message
     * @param message - descriptive error message about the violation
     */
    public InvalidWithdrawalException(String message) {
        super(message);
    }
    
    /**
     * Constructor with error message and cause
     * @param message - descriptive error message about the violation
     * @param cause - the cause of the exception
     */
    public InvalidWithdrawalException(String message, Throwable cause) {
        super(message, cause);
    }
}
