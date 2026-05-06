//// src/main/java/com/example/warehouse/mapper/WarehouseMapper.java
//package com.example.warehouse.mapper;
//
//import com.example.warehouse.dto.request.WarehouseRequest;
//import com.example.warehouse.dto.response.WarehouseResponse;
//import com.example.warehouse.entity.Warehouse;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.MappingTarget;
//
//@Mapper(componentModel = "spring")
//public interface WarehouseMapper {
//    
//    Warehouse toEntity(WarehouseRequest request);
//    
//    WarehouseResponse toResponse(Warehouse warehouse);
//    
//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "inventories", ignore = true)
//    @Mapping(target = "allocations", ignore = true)
//    void updateEntity(@MappingTarget Warehouse warehouse, WarehouseRequest request);
//}