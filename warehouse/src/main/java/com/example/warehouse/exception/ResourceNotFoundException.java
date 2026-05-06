// src/main/java/com/example/warehouse/exception/ResourceNotFoundException.java
package com.example.warehouse.exception;

@SuppressWarnings("serial")
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}