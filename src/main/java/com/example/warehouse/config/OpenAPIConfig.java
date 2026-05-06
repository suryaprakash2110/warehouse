//// src/main/java/com/example/warehouse/config/OpenAPIConfig.java
//package com.example.warehouse.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import io.swagger.v3.oas.models.OpenAPI;
//import io.swagger.v3.oas.models.info.Contact;
//import io.swagger.v3.oas.models.info.Info;
//import io.swagger.v3.oas.models.info.License;
//import io.swagger.v3.oas.models.servers.Server;
//
//import java.util.List;
//
//@Configuration
//public class OpenAPIConfig {
//    
//    @Bean
//    public OpenAPI customOpenAPI() {
//        return new OpenAPI()
//            .info(new Info()
//                .title("Warehouse Allocation System API")
//                .version("1.0.0")
//                .description("Enterprise Warehouse Allocation System for managing product distribution")
//                .contact(new Contact()
//                    .name("Development Team")
//                    .email("support@warehouse.com")
//                    .url("https://warehouse.com"))
//                .license(new License()
//                    .name("Apache 2.0")
//                    .url("http://springdoc.org")))
//            .servers(List.of(
//                new Server().url("http://localhost:8080/api").description("Development Server"),
//                new Server().url("https://api.warehouse.com/api").description("Production Server")
//            ));
//    }
//}