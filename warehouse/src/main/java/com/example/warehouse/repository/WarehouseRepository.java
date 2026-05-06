// src/main/java/com/example/warehouse/repository/WarehouseRepository.java
package com.example.warehouse.repository;

import com.example.warehouse.entity.Warehouse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
    
    // Add this method
    Optional<Warehouse> findByIdAndStatusNot(Long id, String status);
    
    // Add this method for pagination
    Page<Warehouse> findByStatusNot(String status, Pageable pageable);
    
    // Add this method for checking existence
    boolean existsByNameAndStatusNot(String name, String status);
}