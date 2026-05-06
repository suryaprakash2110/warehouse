// src/main/java/com/example/warehouse/exception/InsufficientStockException.java
package com.example.warehouse.exception;

@SuppressWarnings("serial")
public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}