//// src/main/java/com/example/warehouse/mapper/StockTransferMapper.java
//package com.example.warehouse.mapper;
//
//import com.example.warehouse.dto.response.StockTransferResponse;
//import com.example.warehouse.entity.StockTransfer;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//
//@Mapper(componentModel = "spring")
//public interface StockTransferMapper {
//    
//    @Mapping(source = "id", target = "transferId")
//    @Mapping(source = "sourceWarehouse.id", target = "sourceWarehouseId")
//    @Mapping(source = "sourceWarehouse.name", target = "sourceWarehouseName")
//    @Mapping(source = "targetWarehouse.id", target = "targetWarehouseId")
//    @Mapping(source = "targetWarehouse.name", target = "targetWarehouseName")
//    @Mapping(source = "product.id", target = "productId")
//    @Mapping(source = "product.name", target = "productName")
//    @Mapping(source = "product.sku", target = "productSku")
//    StockTransferResponse toResponse(StockTransfer transfer);
//}