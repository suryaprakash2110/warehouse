// src/main/java/com/example/warehouse/exception/InvalidOperationException.java
package com.example.warehouse.exception;

@SuppressWarnings("serial")
public class InvalidOperationException extends RuntimeException {
    public InvalidOperationException(String message) {
        super(message);
    }
}