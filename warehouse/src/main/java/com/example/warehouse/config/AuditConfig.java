// src/main/java/com/example/warehouse/config/AuditConfig.java
package com.example.warehouse.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing  // Keep only here
public class AuditConfig {
}