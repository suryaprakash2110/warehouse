// src/main/java/com/example/warehouse/mapper/AllocationMapper.java (continued)
//package com.example.warehouse.mapper;
//
//import com.example.warehouse.dto.response.AllocationResponse;
//import com.example.warehouse.entity.Allocation;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//
//@Mapper(componentModel = "spring")
//public interface AllocationMapper {
//    
//    @Mapping(source = "product.id", target = "productId")
//    @Mapping(source = "product.sku", target = "productSku")
//    @Mapping(source = "product.name", target = "productName")
//    @Mapping(source = "warehouse.id", target = "warehouseId")
//    @Mapping(source = "warehouse.name", target = "warehouseName")
//    @Mapping(source = "id", target = "allocationId")
//    AllocationResponse toResponse(Allocation allocation);
//}