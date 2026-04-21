// Task 13: Exception Handling & Validation | Aim: Custom exception for missing resources
package com.vtu26102.task13.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
