//// src/main/java/com/example/warehouse/mapper/ProductMapper.java
//package com.example.warehouse.mapper;
//
//import com.example.warehouse.dto.request.ProductRequest;
//import com.example.warehouse.dto.response.ProductResponse;
//import com.example.warehouse.entity.Product;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.MappingTarget;
//
//@Mapper(componentModel = "spring")
//public interface ProductMapper {
//    
//    Product toEntity(ProductRequest request);
//    
//    ProductResponse toResponse(Product product);
//    
//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "inventories", ignore = true)
//    @Mapping(target = "allocations", ignore = true)
//    void updateEntity(@MappingTarget Product product, ProductRequest request);
//}