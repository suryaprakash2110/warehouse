// src/main/java/com/example/warehouse/WarehouseApplication.java
package com.example.warehouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WarehouseApplication {
    public static void main(String[] args) {
        SpringApplication.run(WarehouseApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("Warehouse System Started!");
        System.out.println("========================================");
        System.out.println("API URL: http://localhost:8080/api/warehouses");
        System.out.println("========================================\n");
    }
}